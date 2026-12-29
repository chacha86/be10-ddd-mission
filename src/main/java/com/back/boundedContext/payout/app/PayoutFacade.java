package com.back.boundedContext.payout.app;

import com.back.boundedContext.payout.app.usecase.*;
import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PayoutFacade {

    private final PayoutSyncMemberUseCase payoutSyncMemberUseCase;
    private final PayoutCreateUseCase payoutCreateUseCase;
    private final PayoutAddUseCase payoutAddUseCase;
    private final CollectPayoutItemsMoreUseCase collectPayoutItemsMoreUseCase;
    private final PayoutSupport payoutSupport;
    private final PayoutExecutionUseCase payoutExecutionUseCase;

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
    public int collectPayoutItemsMore(int limit){
        return collectPayoutItemsMoreUseCase.collect(limit);
    }

    @Transactional(readOnly = true)
    public List<PayoutCandidateItem> findPayoutCandidateItems(){
        return payoutSupport.findPayoutCandidateItems();
    }

    @Transactional(readOnly = true)
    public List<Payout> findPayouts(){
        return payoutSupport.findPayouts();
    }

    @Transactional
    public int execution(int limit){
        return payoutExecutionUseCase.execution(limit);
    }
}
