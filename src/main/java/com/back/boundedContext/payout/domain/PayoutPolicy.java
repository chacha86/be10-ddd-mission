package com.back.boundedContext.payout.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * 결제 후 정산서에 항목을 담기까지 기다릴 일수를 설정한다.
 * 대기 기간이 지나면 정산서에 담을 수 있고, 실제 지급일은 정산 집행 시점에 결정된다.
 */
@Configuration
public class PayoutPolicy {
    public static int PAYOUT_READY_WAITING_DAYS;

    @Value("${custom.payout.readyWaitingDays}")
    public void setPayoutReadyWaitingDays(int payoutReadyWaitingDays) {
        PAYOUT_READY_WAITING_DAYS = payoutReadyWaitingDays;
    }
}
