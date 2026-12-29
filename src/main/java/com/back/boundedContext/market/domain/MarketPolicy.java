package com.back.boundedContext.market.domain;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Getter
public class MarketPolicy {

    private final double productPayoutRate;

    public MarketPolicy(
            @Value("${custom.market.product.payout-rate}") double productPayoutRate
    ) {
        this.productPayoutRate = productPayoutRate;
    }

    public static long calculateSalePriceWithoutFee(
            long salePrice,
            double payoutRate
    ) {
        return Math.round(salePrice * payoutRate / 100);
    }

    public static long calculatePayoutFee(
            long salePrice,
            double payoutRate
    ) {
        return salePrice
                - calculateSalePriceWithoutFee(salePrice, payoutRate);
    }
}
