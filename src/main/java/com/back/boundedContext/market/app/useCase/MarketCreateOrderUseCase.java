package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.MarketPolicy;
import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final MarketPolicy marketPolicy;

    public RsData<Order> createOrder(Cart cart) {
        Order order = orderRepository.save(
                new Order(cart, marketPolicy.getProductPayoutRate()));

        cart.clearItems();

        return new RsData<>(
                "201-1",
                "%d번 주문이 생성되었습니다.".formatted(order.getId()),
                order
        );
    }
}
