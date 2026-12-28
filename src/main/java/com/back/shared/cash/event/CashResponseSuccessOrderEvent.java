package com.back.shared.cash.event;

import com.back.shared.market.dto.MarketOrderDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@Getter
public class CashResponseSuccessOrderEvent {
    private final MarketOrderDto order;
}
