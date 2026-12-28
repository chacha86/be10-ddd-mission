package com.back.shared.cash.event;

import com.back.shared.market.dto.OrderInfo;

public record CashOrderPaymentSucceededEvent(
        OrderInfo orderInfo,
        long pgPaymentAmount
) {
}