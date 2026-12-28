package com.back.shared.market.event;

import java.math.BigDecimal;

public record MarketOrderPaymentRequestedEvent(
        int orderId,
        int buyerId,
        BigDecimal pgPaymentAmount,
        BigDecimal totalSalePrice
) { }
