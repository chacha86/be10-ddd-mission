package com.back.boundedContext.market.app.usecase.order.command;

public record PaymentConfirmCommand(
        String paymentKey,
        String orderId,
        Long amount
) { }
