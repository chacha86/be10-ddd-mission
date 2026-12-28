package com.back.boundedContext.cash.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CashPolicy {
    public static int HOLDER_ID;

    @Value("${cash.policy.holder-id}")
    public void setHoldingMemberId(int id) {
        HOLDER_ID = id;
    }
}
