package com.back.boundedContext.member.app.useCase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberUpdateActivityScoreUseCase {

    private final MemberRepository memberRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public RsData<Member> increaseActivityScore(int memberId, int amount) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new DomainException("404-1", "회원을 찾지 못했습니다"));

        if (amount != 0) {
            member.increaseActivityScore(amount);
        }

        eventPublisher.publish(
                new MemberModifiedEvent(MemberInfo.fromMember(member))
        );

        return new RsData<>("200-1", "활동점수가 변경되었습니다", member);

    }
}
