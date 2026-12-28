package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketRequestOrderPaymentUseCase {

    private final EventPublisher eventPublisher;

    public void requestPayment(Order order, long pgPaymentAmount) {
        order.requestPayment();

        eventPublisher.publish(
                new MarketOrderPaymentRequestedEvent(
                        new OrderInfo(order),
                        pgPaymentAmount
                )
        );
    }
}