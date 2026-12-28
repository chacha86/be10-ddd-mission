package com.back.boundedContext.payout.app.useCase;

import com.back.boundedContext.payout.domain.entity.PayoutMember;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.payout.event.PayoutMemberCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayoutSyncMemberUseCase {

    private final PayoutMemberRepository payoutMemberRepository;
    private final EventPublisher eventPublisher;

    public PayoutMember syncMember(MemberInfo memberInfo) {

        boolean isNew = !payoutMemberRepository.existsById(memberInfo.id());

        PayoutMember member = payoutMemberRepository.save(
                new PayoutMember(memberInfo)
        );

        if (isNew) {
            eventPublisher.publish(
                    new PayoutMemberCreatedEvent(member.toInfo())
            );
        }

        return member;
    }
}
