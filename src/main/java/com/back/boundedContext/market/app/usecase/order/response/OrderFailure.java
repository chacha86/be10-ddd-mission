package com.back.boundedContext.market.app.usecase.order.response;

public record OrderFailure(
        String errorCode,
        String message
) {
}
