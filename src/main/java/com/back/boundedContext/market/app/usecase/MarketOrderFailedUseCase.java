package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.global.exception.DomainException;
import com.back.shared.cash.event.CashResponseFailedOrderEvent;
import com.back.shared.market.dto.MarketOrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketOrderFailedUseCase {
    private final OrderRepository orderRepository;

    public void handle(MarketOrderDto dto){
        Order order = orderRepository.findById(dto.getId()).orElseThrow(() -> new DomainException("404-4", "주문을 찾을 수 없습니다."));
        order.clearRequestPaymentDate();
    }
}
