package com.back.boundedContext.cash.app.facade.command;

import java.math.BigDecimal;

public record PaymentRequestCommand(
        int orderId,
        int buyerId,
        BigDecimal pgPaymentAmount,
        BigDecimal totalSalePrice
) {
}
