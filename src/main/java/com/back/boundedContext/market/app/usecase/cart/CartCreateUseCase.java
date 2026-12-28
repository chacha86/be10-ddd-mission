package com.back.boundedContext.market.app.usecase.cart;

import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.repository.CartRepository;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class CartCreateUseCase {

    private final CartRepository cartRepository;
    private final MarketMemberRepository marketMemberRepository;

    public Cart create(int marketMemberId) {
        MarketMember marketMember = marketMemberRepository.getReferenceById(marketMemberId);
        return cartRepository.save(new Cart(marketMember));
    }
}
