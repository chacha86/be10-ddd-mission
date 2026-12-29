package com.back.boundedContext.payout.domain;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Getter
@Component
public class PayoutPolicy {

    private final int readyWaitingDays;

    public PayoutPolicy(
            @Value("${custom.payout.readyWaitingDays}")
            int readyWaitingDays
    ) {
        this.readyWaitingDays = readyWaitingDays;
    }

    public LocalDateTime getPayoutReadyBefore() {
        return LocalDateTime.now()
                .minusDays(readyWaitingDays)
                .toLocalDate()
                .atStartOfDay();
    }
}