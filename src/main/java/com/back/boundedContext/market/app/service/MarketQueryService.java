package com.back.boundedContext.market.app.service;

import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.domain.entity.Product;
import com.back.boundedContext.market.out.repository.CartRepository;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.boundedContext.market.out.repository.OrderRepository;
import com.back.boundedContext.market.out.repository.ProductRepository;
import com.back.shared.market.dto.OrderInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MarketQueryService {

    private final ProductRepository productRepository;
    private final MarketMemberRepository marketMemberRepository;
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public OrderInfo findPayableOrderInfo(int orderId) {
        Order order = findOrderById(orderId)
                .orElseThrow();

        order.validatePayable();

        return new OrderInfo(order);
    }

    public Optional<Order> findOrderById(int id) {
        return orderRepository.findById(id);
    }

    public long countOrders() {
        return orderRepository.count();
    }

    public Optional<Cart> findCartByBuyer(MarketMember buyer) {
        return cartRepository.findByBuyer(buyer);
    }

    public Optional<Product> findProductById(int id) {
        return productRepository.findById(id);
    }

    public long countProducts() {
        return productRepository.count();
    }

    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketMemberRepository.findByUsername(username);
    }


}