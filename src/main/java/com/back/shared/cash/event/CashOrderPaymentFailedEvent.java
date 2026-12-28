package com.back.shared.cash.event;

public record CashOrderPaymentFailedEvent(
        int orderId,
        String errorCode,
        String msg
) {
}
