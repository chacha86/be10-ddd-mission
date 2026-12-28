package com.back.boundedContext.market.out.repository;

import com.back.boundedContext.market.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
