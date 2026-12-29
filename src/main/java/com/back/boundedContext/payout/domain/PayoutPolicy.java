package com.back.boundedContext.payout.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PayoutPolicy {
    public static int PAYOUT_READY_WAITING_DAYS;

    @Value("${payout.policy.payout-ready-waiting-days}")
    public void setPayoutReadyWaitingDays(int days) {
        PAYOUT_READY_WAITING_DAYS = days;
    }
}
