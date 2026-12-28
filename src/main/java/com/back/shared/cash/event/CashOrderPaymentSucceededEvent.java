package com.back.shared.cash.event;

import java.math.BigDecimal;

public record CashOrderPaymentSucceededEvent(
        int orderId,
        BigDecimal pgPaymentAmount
) {
}
