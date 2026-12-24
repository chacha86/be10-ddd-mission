package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.out.repository.CartRepository;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateCartUseCase {

    private final MarketMemberRepository marketMemberRepository;
    private final CartRepository cartRepository;

    public RsData<Cart> createCart(MarketMemberInfo memberInfo) {

        MarketMember buyer = marketMemberRepository
                .getReferenceById(memberInfo.id());

        Cart cart = new Cart(buyer);

        cartRepository.save(cart);

        return new RsData<>(
                "201-1",
                "장바구니가 생성되었습니다.",
                cart
        );
    }
}
