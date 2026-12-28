package com.back.boundedContext.payout.app.useCase;

import com.back.shared.market.dto.OrderInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PayoutAddPayoutCandidateItemsUseCase {

    public void addPayoutCandidateItems(OrderInfo orderInfo) {
        log.debug("addPayoutCandidateItems.order: {}", orderInfo.id());
    }
}