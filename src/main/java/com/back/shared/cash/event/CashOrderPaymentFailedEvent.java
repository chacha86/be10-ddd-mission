package com.back.shared.cash.event;

import com.back.standard.ResultType;

public record CashOrderPaymentFailedEvent(
        int orderId,
        String errorCode,
        String msg
) implements ResultType {

    @Override
    public String getResultCode() {
        return errorCode;
    }

    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public <T> T getData() {
        return ResultType.super.getData();
    }
}
