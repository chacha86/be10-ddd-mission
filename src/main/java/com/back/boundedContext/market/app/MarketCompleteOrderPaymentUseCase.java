package com.back.boundedContext.market.app;

import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;

    /**
     * 결제 성공 시 Order의 결제일시를 변경해주는 로직 호출
     * @param event 결제 성공 이벤트
     */
    public void handle(CashOrderPaymentSucceededEvent event) {
        Order order = orderRepository.findById(event.getOrder().getId()).get();

        order.completePayment();
    }

}
