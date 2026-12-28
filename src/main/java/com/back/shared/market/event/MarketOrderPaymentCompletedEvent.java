package com.back.shared.market.event;

import com.back.shared.market.dto.OrderInfo;

public record MarketOrderPaymentCompletedEvent(
        OrderInfo orderInfo
) {
}