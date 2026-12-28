package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.event.MarketOrderPaymentCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;

    public void completePayment(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        if (order.isPaid()) return;

        order.completePayment();

        eventPublisher.publish(
                new MarketOrderPaymentCompletedEvent(
                        new OrderInfo(order)
                )
        );
    }
}
