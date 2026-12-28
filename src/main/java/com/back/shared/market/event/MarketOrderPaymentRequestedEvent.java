package com.back.shared.market.event;

import com.back.shared.market.dto.OrderInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class MarketOrderPaymentRequestedEvent {

    private final OrderInfo orderInfo;
    private final long pgPaymentAmount;

}
