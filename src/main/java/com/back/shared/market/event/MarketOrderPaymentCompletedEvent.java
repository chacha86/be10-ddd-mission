package com.back.shared.market.event;

public record MarketOrderPaymentCompletedEvent(
        int orderId
) {
}
