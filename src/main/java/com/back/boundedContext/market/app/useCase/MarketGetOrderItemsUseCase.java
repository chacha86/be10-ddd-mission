package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.app.mapper.OrderItemMapper;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.shared.market.dto.OrderItemInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarketGetOrderItemsUseCase {

    private final OrderRepository orderRepository;

    public List<OrderItemInfo> getItems(int orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("주문이 존재하지 않습니다."));

        return order.getItems()
                .stream()
                .map(OrderItemMapper::toInfo)
                .toList();
    }
}
