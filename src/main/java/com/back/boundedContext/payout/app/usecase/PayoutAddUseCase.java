package com.back.boundedContext.payout.app.usecase;

import com.back.shared.market.dto.MarketOrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PayoutAddUseCase {

    public void add (MarketOrderDto dto){
        System.out.println("addPayoutCandidateItems.order: " + dto.getId());
    }
}
