package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MarketRequestOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public void requestPayment(int orderId, long pgPaymentAmount) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        requestPayment(order, pgPaymentAmount);
    }

    public void requestPayment(Order order, long pgPaymentAmount) {

        order.validatePayable();
        order.requestPayment();

        eventPublisher.publish(
                new MarketOrderPaymentRequestedEvent(
                        new OrderInfo(order),
                        pgPaymentAmount
                )
        );
    }
}