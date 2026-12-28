package com.back.boundedContext.market.app;

import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;

    /**
     * 주문을 조회해 결제 완료 시각을 기록한다.
     * @param orderId 주문 ID
     */
    public void completePayment(int orderId) {
        Order order = orderRepository.findById(orderId).get();

        order.completePayment();
    }

}
