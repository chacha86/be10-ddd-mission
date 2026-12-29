package com.back.boundedContext.payout.app.facade;

import com.back.boundedContext.payout.app.PayoutQueryService;
import com.back.boundedContext.payout.app.useCase.PayoutAddPayoutCandidateItemsUseCase;
import com.back.boundedContext.payout.app.useCase.PayoutCollectPayoutItemsMoreUseCase;
import com.back.boundedContext.payout.app.useCase.PayoutCreatePayoutUseCase;
import com.back.boundedContext.payout.app.useCase.PayoutSyncMemberUseCase;
import com.back.boundedContext.payout.domain.entity.Payout;
import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PayoutFacade {

    private final PayoutSyncMemberUseCase payoutSyncMemberUseCase;
    private final PayoutCreatePayoutUseCase payoutCreatePayoutUseCase;
    private final PayoutAddPayoutCandidateItemsUseCase payoutAddPayoutCandidateItemsUseCase;
    private final PayoutCollectPayoutItemsMoreUseCase payoutCollectPayoutItemsMoreUseCase;
    private final PayoutQueryService payoutQueryService;

    public List<PayoutCandidateItem> findPayoutCandidateItems() {
        return payoutQueryService.findPayoutCandidateItems();
    }

    @Transactional
    public void syncMember(MemberInfo memberInfo) {
        payoutSyncMemberUseCase.syncMember(memberInfo);
    }

    @Transactional
    public Payout createPayout(int payeeId) {
        return payoutCreatePayoutUseCase.createPayout(payeeId);
    }

    @Transactional
    public void addPayoutCandidateItems(OrderInfo orderInfo) {
        payoutAddPayoutCandidateItemsUseCase
                .addPayoutCandidateItems(orderInfo);
    }

    @Transactional
    public RsData<Integer> collectPayoutItemsMore(int limit) {
        return payoutCollectPayoutItemsMoreUseCase.collectPayoutItemsMore(limit);
    }
}