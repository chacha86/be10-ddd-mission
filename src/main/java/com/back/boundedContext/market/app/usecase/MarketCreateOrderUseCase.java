package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateOrderUseCase {

    private final OrderRepository orderRepository;

    public RsData<Order> create(Cart cart){
        Order order = orderRepository.save(new Order(cart));

        cart.clearItems();

        return new RsData<>("201-7", "%d번 주문이 생성되었습니다.".formatted(order.getId()), order);
    }
}
