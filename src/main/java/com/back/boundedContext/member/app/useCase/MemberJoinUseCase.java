package com.back.boundedContext.member.app.useCase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.event.MemberJoinedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberJoinUseCase  {

    private final MemberRepository memberRepository;
    private final EventPublisher eventPublisher;

    public RsData<Member> join(String username, String password, String nickname) {
        memberRepository.findByUsername(username).ifPresent(m -> {
            throw new DomainException("409-1", "이미 존재하는 username 입니다.");
        }); //(중요) 실패는 무조건 예외처리해야함 return으로 해버릴시 커밋되어버릴수도요..

        Member member = memberRepository.save(new Member(username, password, nickname));

        eventPublisher.publish(
                new MemberJoinedEvent(
                        new MemberDto(member)
                )
        );

        return new RsData<>(
                "200-1",
                "%d번 회원이 생성되었습니다.".formatted(member.getId()),
                member
        );
    }
}
