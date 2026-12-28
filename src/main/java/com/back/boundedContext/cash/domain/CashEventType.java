package com.back.boundedContext.cash.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CashEventType {

    CHARGE_BANK_TRANSFER("무통장 입금"),
    CHARGE_TOSS_PAYMENTS("토스페이먼츠 충전"),
    WITHDRAW_BANK_TRANSFER("계좌 출금"),
    USE_ORDER_PAYMENT("주문 결제"),
    HOLD_ORDER_PAYMENT("주문 대금 임시 보관");

    private final String description;
}