package com.back.boundedContext.market.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MarketPolicy {
    public static int PRODUCT_PAYOUT_RATE;

    @Value("${market.policy.product-payout-rate}")
    public void setProductPayoutRate(int rate) {
        PRODUCT_PAYOUT_RATE = rate;
    }
}
