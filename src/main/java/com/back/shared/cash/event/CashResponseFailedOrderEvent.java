package com.back.shared.cash.event;

import com.back.shared.market.dto.MarketOrderDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CashResponseFailedOrderEvent {

    private final String resultCode;
    private final String msg;
    private final MarketOrderDto order;
}