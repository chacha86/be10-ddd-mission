package com.back.boundedContext.member.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.event.MemberJoinedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 회원 가입을 처리하는 유스케이스입니다.
 */
@Service
@RequiredArgsConstructor
public class MemberJoinUseCase {
    private final MemberRepository memberRepository;
    private final EventPublisher eventPublisher;

    /**
     * 사용자 이름의 중복 여부를 확인한 후 신규 회원을 등록합니다.
     *
     * @param username 사용자 이름
     * @param password 비밀번호
     * @param nickname 닉네임
     * @return 등록된 회원
     * @throws DomainException 이미 존재하는 사용자 이름인 경우
     */
    public RsData<Member> join(String username, String password, String nickname) {
        memberRepository.findByUsername(username).ifPresent(m -> {
            throw new DomainException("409-1", "이미 존재하는 username 입니다.");
        });
        Member member = memberRepository.save(new Member(username, password, nickname));

        // 새로운 사용자가 등록 이벤트를 발행한다.
        eventPublisher.publish(
                new MemberJoinedEvent(
                        new MemberDto(member)
                )
        );


        return new RsData<>("201-1", "%d번 회원이 생성되었습니다".formatted(member.getId()), member);
    }
}