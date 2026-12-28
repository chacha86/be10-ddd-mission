package com.back.shared.market.event;

import com.back.shared.market.dto.MarketOrderDto;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class MarketOrderPaymentRequestedEvent {
    private final MarketOrderDto marketOrderDto;
}
