package com.back.boundedContext.market.app.usecase.order;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.out.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateOrderUseCase {

    private final OrderRepository orderRepository;

    public Order create(Cart cart) {
        Order order = orderRepository.save(new Order(cart));
        cart.clearItems();
        return order;
    }
}
