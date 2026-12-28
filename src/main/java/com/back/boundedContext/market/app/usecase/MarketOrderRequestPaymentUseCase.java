package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.Order;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketOrderRequestPaymentUseCase {

    private final EventPublisher eventPublisher;

    public void requestPayment(Order order, long payment){
        order.requestPayment();
        eventPublisher.publish(new MarketOrderPaymentRequestedEvent(order.toDto(payment)));
    }
}
