package com.back.boundedContext.market.domain;

import com.back.boundedContext.market.app.usecase.order.response.OrderFailure;
import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

@Getter
public class PaymentExecutionResult {
    private final String paymentKey;
    private final String orderId;
    private final OrderStatus status;
    private final OrderFailure orderFailure;

    @Builder
    public PaymentExecutionResult(String paymentKey, String orderId,
                                  OrderStatus status, OrderFailure orderFailure) {
        this.paymentKey = paymentKey;
        this.orderId = orderId;
        this.status = Objects.requireNonNull(status, "status는 필수입니다.");
        this.orderFailure = orderFailure;
    }

    public OrderStatus paymentStatus() {
        return status;
    }
}
