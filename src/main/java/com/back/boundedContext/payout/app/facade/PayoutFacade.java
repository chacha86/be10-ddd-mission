package com.back.boundedContext.payout.app.facade;

import com.back.boundedContext.payout.app.support.PayoutSupport;
import com.back.boundedContext.payout.app.usecase.PayoutAddPayoutCandidateItemsUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutCollectPayoutItemsMoreUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutCreatePayoutUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutSyncMemberUseCase;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutFacade {

    private final PayoutSupport payoutSupport;
    private final PayoutSyncMemberUseCase payoutSyncMemberUseCase;
    private final PayoutCreatePayoutUseCase payoutCreatePayoutUseCase;
    private final PayoutCollectPayoutItemsMoreUseCase payoutCollectPayoutItemsMoreUseCase;
    private final PayoutAddPayoutCandidateItemsUseCase payoutAddPayoutCandidateItemsUseCase;

    @Transactional
    public void syncMember(MemberDto memberDto) {
        payoutSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public void addPayoutCandidateItems(int orderId, LocalDateTime paymentDate) {
        payoutAddPayoutCandidateItemsUseCase.addPayoutCandidateItems(orderId, paymentDate);
    }

    @Transactional
    public void createPayout(PayoutMemberDto memberDto) {
        payoutCreatePayoutUseCase.createPayout(memberDto);
    }

    public List<PayoutCandidateItem> findPayoutCandidateItems() {
        return payoutSupport.findPayoutCandidateItems();
    }

    @Transactional
    public int collectPayoutItemsMore(int limit) {
        return payoutCollectPayoutItemsMoreUseCase.collectPayoutItemsMore(limit);
    }
}
