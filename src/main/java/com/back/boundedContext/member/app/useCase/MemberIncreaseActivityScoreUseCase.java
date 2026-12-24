package com.back.boundedContext.member.app.useCase;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.exception.DomainException;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberIncreaseActivityScoreUseCase {

    private final MemberRepository memberRepository;
    private final EventPublisher eventPublisher;

    public void increaseActivityScore(int memberId, int score) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new DomainException(
                        "404-1", "회원이 존재하지 않습니다"));

        member.increaseActivityScore(score);


        eventPublisher.publish(
                new MemberModifiedEvent(MemberInfo.fromMember(member))
        );
    }
}