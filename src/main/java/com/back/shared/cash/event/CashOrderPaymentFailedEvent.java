package com.back.shared.cash.event;

import com.back.shared.market.dto.OrderInfo;
import com.back.standard.resultType.ResultType;

public record CashOrderPaymentFailedEvent(
        String resultCode,
        String msg,
        OrderInfo orderInfo,
        long pgPaymentAmount,
        long shortfallAmount
) implements ResultType {

    @Override
    public String getResultCode() {
        return resultCode;
    }

    @Override
    public String getMsg() {
        return msg;
    }
}