package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.CartRepository;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.boundedContext.market.out.OrderRepository;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateOrderUseCase {
    private final MarketMemberRepository marketMemberRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public RsData<Order> createOrder(Cart cart) {
        Order _order = new Order(cart);

        Order order = orderRepository.save(_order);

        cart.clearItem();

        return new RsData<>(
                "201-1",
                order.getId() + "번 주문이 생성되었습니다.",
                order
        );
    }
}