package com.back.boundedContext.payout.domain;

import org.springframework.beans.factory.annotation.Value;

public class PayoutPolicy {
    public static int PAYOUT_READY_WAITING_DAYS;

    @Value("${custom.payout.readyWaitingDays}")
    public void setPayoutReadyWaitingDays(int days){
        PAYOUT_READY_WAITING_DAYS = days;
    }


}
