package com.back.boundedContext.payout.app.facade;

import com.back.boundedContext.payout.app.usecase.PayoutAddPayoutCandidateItemsUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutCreatePayoutUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutSyncMemberUseCase;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PayoutFacade {

    private final PayoutSyncMemberUseCase payoutSyncMemberUseCase;
    private final PayoutAddPayoutCandidateItemsUseCase payoutAddPayoutCandidateItemsUseCase;
    private final PayoutCreatePayoutUseCase payoutCreatePayoutUseCase;

    @Transactional
    public void syncMember(MemberDto memberDto) {
        payoutSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public void addPayoutCandidateItems(int orderId) {
        payoutAddPayoutCandidateItemsUseCase.addPayoutCandidateItems(orderId);
    }

    @Transactional
    public void createPayout(PayoutMemberDto memberDto) {
        payoutCreatePayoutUseCase.createPayout(memberDto);
    }
}
