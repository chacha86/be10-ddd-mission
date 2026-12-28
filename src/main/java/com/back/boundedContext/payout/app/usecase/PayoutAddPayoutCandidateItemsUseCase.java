package com.back.boundedContext.payout.app.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PayoutAddPayoutCandidateItemsUseCase {

    public void addPayoutCandidateItems(int orderId) {
        log.debug("addPayoutCandidateItems.order: {}", orderId);
    }
}
