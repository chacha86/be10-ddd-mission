package com.back.boundedContext.payout.domain.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PayoutEventType {

    PRODUCT_SALE_COMMISSION("정산 상품판매 수수료"),
    PRODUCT_SALE_PROCEEDS("정산 상품판매 대금");

    private final String description;
}