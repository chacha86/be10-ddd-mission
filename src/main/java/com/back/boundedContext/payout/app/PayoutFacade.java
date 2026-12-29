package com.back.boundedContext.payout.app;

import com.back.boundedContext.payout.app.usecase.CollectPayoutItemsMoreUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutAddUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutCreateUseCase;
import com.back.boundedContext.payout.app.usecase.PayoutSyncMemberUseCase;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class PayoutFacade {

    private final PayoutSyncMemberUseCase payoutSyncMemberUseCase;
    private final PayoutCreateUseCase payoutCreateUseCase;
    private final PayoutAddUseCase payoutAddUseCase;
    private final CollectPayoutItemsMoreUseCase collectPayoutItemsMoreUseCase;

    @Transactional
    public PayoutMemberDto syncMember(MemberDto dto){
        return payoutSyncMemberUseCase.sync(dto);
    }

    @Transactional
    public void createPayout(PayoutMemberDto dto){
        payoutCreateUseCase.create(dto);
    }

    @Transactional
    public void addPayment(MarketOrderDto dto){
        payoutAddUseCase.add(dto);
    }

    @Transactional
    public void collectPayoutItemsMore(int limit){
        collectPayoutItemsMoreUseCase.collect(limit);
    }

}
