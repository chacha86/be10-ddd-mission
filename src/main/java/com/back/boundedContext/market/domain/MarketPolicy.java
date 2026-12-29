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

    public static long calculatePayoutFee(long salePrice) {
        return salePrice - calculateSalePriceWithoutFee(salePrice);
    }

    public static long calculateSalePriceWithoutFee(long salePrice) {
        return Math.round(salePrice * PRODUCT_PAYOUT_RATE / 100);
    }
}
