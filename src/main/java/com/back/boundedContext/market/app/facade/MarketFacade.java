package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.support.MarketSupport;
import com.back.boundedContext.market.app.usecase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.app.usecase.ProductCreateCommand;
import com.back.boundedContext.market.app.usecase.ProductCreateUseCase;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarketFacade {

    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final ProductCreateUseCase productCreateUseCase;
    private final MarketSupport marketSupport;

    public MarketMember syncMember(MemberDto memberDto) {
        return marketSyncMemberUseCase.syncMember(memberDto);
    }

    public Product createProduct(ProductCreateCommand command) {
        return productCreateUseCase.createProduct(command);
    }

    public long productsCount() {
        return marketSupport.countProducts();
    }

    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketSupport.findMemberByUsername(username);
    }
}
