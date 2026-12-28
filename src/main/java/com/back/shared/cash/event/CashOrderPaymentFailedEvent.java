package com.back.shared.cash.event;

import com.back.shared.market.dto.OrderInfo;

public record CashOrderPaymentFailedEvent(
        String resultCode,
        String msg,
        OrderInfo orderInfo,
        long pgPaymentAmount,
        long shortfallAmount
) {
}