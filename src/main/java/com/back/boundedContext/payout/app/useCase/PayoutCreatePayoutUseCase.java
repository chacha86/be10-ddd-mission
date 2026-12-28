package com.back.boundedContext.payout.app.useCase;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PayoutCreatePayoutUseCase {

    public void createPayout(int payeeId) {
        log.debug("createPayout.payee: {}", payeeId);
    }
}
