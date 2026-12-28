package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.repository.PayoutMemberRepository;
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
    public PayoutMember syncMember(MemberDto memberDto) {
        if (isNewMember(memberDto.getId()))
            publishCashMemberCreatedEvent(memberDto);

        return payoutMemberRepository.save(PayoutMember.of(memberDto));
    }

    private void publishCashMemberCreatedEvent(MemberDto memberDto) {
        eventPublisher.publish(new PayoutMemberCreatedEvent(memberDto));
    }

    private boolean isNewMember(int memberId) {
        return !payoutMemberRepository.existsById(memberId);
    }
}
