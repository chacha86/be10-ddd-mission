package com.back.boundedContext.market.out;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MarketCartRepository extends JpaRepository<Cart, Integer> {
    Optional<Cart> findByMarketMember(MarketMember marketMember);
}
