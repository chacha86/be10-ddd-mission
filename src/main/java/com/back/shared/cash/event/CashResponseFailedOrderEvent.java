package com.back.shared.cash.event;

import com.back.shared.market.dto.MarketOrderDto;
import com.back.standard.resultType.ResultType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CashResponseFailedOrderEvent implements ResultType {

    private final String resultCode;
    private final String msg;
    private final MarketOrderDto order;
}