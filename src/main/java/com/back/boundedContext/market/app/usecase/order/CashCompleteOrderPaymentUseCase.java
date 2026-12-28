package com.back.boundedContext.market.app.usecase.order;

import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CashCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;

    public void completePayment(CashOrderPaymentSucceededEvent event) {
        Order order = findOrder(event.orderId());
        order.completePayment();
    }

    public Order findOrder(int orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("주문이 없습니다. orderId = " + orderId));
    }
}
