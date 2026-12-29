package com.back.shared.market.event;

import java.time.LocalDateTime;

public record MarketOrderPaymentCompletedEvent(
        int orderId,
        LocalDateTime paymentDate
) {
}
