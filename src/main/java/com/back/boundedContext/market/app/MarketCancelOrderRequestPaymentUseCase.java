package com.back.boundedContext.market.app;

import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCancelOrderRequestPaymentUseCase {
    private final OrderRepository orderRepository;

    /**
     * 결제 실패 시 결제일시를 null로 처리하는 로직 호출
     * @param event 결제 실패 이벤트
     */
    public void handle(CashOrderPaymentFailedEvent event) {
        Order order = orderRepository.findById(event.getOrder().getId()).get();
        order.cancelRequestPayment();
    }

}
