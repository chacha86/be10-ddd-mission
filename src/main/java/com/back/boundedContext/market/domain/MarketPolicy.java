package com.back.boundedContext.market.domain;

import org.springframework.stereotype.Service;

@Service
public class MarketPolicy {

    public static final double PRODUCT_PAYOUT_RATE = 90;

    public double getProductPayoutRate() {
        return PRODUCT_PAYOUT_RATE;
    }
}
