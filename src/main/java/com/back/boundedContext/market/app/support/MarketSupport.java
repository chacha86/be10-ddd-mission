package com.back.boundedContext.market.app.support;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.repository.CartRepository;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.boundedContext.market.out.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MarketSupport {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final MarketMemberRepository marketMemberRepository;

    public long countProducts() {
        return productRepository.count();
    }

    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketMemberRepository.findByUsername(username);
    }

    public Optional<Cart> findCartByBuyer(MarketMember user1Member) {
        return cartRepository.findById(user1Member.getId());
    }

    public Optional<Product> findProductById(int id) {
        return productRepository.findById(id);
    }

    public long ordersCount() {
        return orderRepository.count();
    }

    public Optional<Order> findOrderById(int orderId) {
        return orderRepository.findById(orderId);
    }
}
