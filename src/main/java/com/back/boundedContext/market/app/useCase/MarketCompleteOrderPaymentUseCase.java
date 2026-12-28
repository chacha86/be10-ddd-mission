package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;

    public void handle(CashOrderPaymentSucceededEvent event) {

        Order order = orderRepository
                .findById(event.orderInfo().id())
                .orElseThrow();

        order.completePayment();
    }
}
