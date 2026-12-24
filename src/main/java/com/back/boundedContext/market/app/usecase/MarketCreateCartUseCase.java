package com.back.boundedContext.market.app.usecase;


import com.back.boundedContext.market.domain.Cart;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.MarketCartRepository;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateCartUseCase {

    private final MarketCartRepository marketCartRepository;

    public RsData<Cart> create(MarketMember member){
        Cart cart = marketCartRepository.findByMarketMember(member)
                .orElseGet(() -> marketCartRepository.save(new Cart(member)));

        return new RsData<>("201-6", "카트 생성", cart);
    }
}
