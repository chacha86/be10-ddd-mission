package com.back.boundedContext.market.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MarketPolicy {

    public static double PRODUCT_PAYOUT_RATE;

    @Value("${custom.market.product.payoutRate}")
    public void setProductPayoutRate(double rate) {
        PRODUCT_PAYOUT_RATE = rate;
    }

    public double getProductPayoutRate() {
        return PRODUCT_PAYOUT_RATE;
    }

    /**
     * 판매 금액에서 원 단위로 반올림한 판매자 정산액을 빼서 플랫폼 수수료를 구한다.
     * 이렇게 계산하면 정산액과 수수료의 합이 항상 판매 금액과 일치한다.
     *
     * @param salePrice 주문 당시 상품 판매 금액(원)
     * @param payoutRate 판매자가 받는 비율(%)
     * @return 플랫폼이 받을 수수료(원)
     */
    public static long calculatePayoutFee(long salePrice, double payoutRate) {
        return salePrice - calculateSalePriceWithoutFee(salePrice, payoutRate);
    }

    /**
     * 판매 금액에 정산 비율을 적용한 뒤 원 단위로 반올림해 판매자 정산액을 구한다.
     * 예를 들어 10,005원에 정산 비율 90%를 적용하면 판매자는 9,005원, 플랫폼은 1,000원을 받는다.
     *
     * @param salePrice 주문 당시 상품 판매 금액(원)
     * @param payoutRate 판매자가 받는 비율(%)
     * @return 수수료를 제외한 판매자 정산액(원)
     */
    public static long calculateSalePriceWithoutFee(long salePrice, double payoutRate) {
        return Math.round(salePrice * payoutRate / 100);
    }
}
