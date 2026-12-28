package com.back.boundedContext.cash.domain;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class CashPolicy {

    private final int holdingMemberId;

    public CashPolicy(
            @Value("${custom.global.holding-member-id}") int holdingMemberId
    ) {
        this.holdingMemberId = holdingMemberId;
    }
}
