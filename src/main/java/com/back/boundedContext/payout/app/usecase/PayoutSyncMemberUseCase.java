package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.event.PayoutMemberCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PayoutSyncMemberUseCase {

    private final PayoutMemberRepository payoutMemberRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public PayoutMember syncMember(MemberDto member) {
        PayoutMember payoutMember = new PayoutMember(
                member.getId(),
                member.getUsername(),
                "",
                member.getNickname(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getActivityScore()
        );
        boolean isNew = !payoutMemberRepository.existsById(member.getId());
        PayoutMember savedMember = payoutMemberRepository.save(payoutMember);

        if (isNew) {
            eventPublisher.publish(new PayoutMemberCreatedEvent(savedMember.toDto()));
        }

        return savedMember;
    }
}
