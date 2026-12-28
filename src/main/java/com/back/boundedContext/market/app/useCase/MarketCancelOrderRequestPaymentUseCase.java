package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCancelOrderRequestPaymentUseCase {

    private final OrderRepository orderRepository;

    public void cancelRequestPayment(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow();

        order.cancelRequestPayment();
    }
}