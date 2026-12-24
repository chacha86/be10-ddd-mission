package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.service.MarketQueryService;
import com.back.boundedContext.market.app.useCase.MarketCreateProductUseCase;
import com.back.boundedContext.market.app.useCase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.domain.entity.Product;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MarketFacade {

    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final MarketQueryService marketQueryService;
    private final MarketCreateProductUseCase marketCreateProductUseCase;

    @Transactional
    public MarketMember syncMember(MemberInfo memberInfo) {
        return marketSyncMemberUseCase.syncMember(memberInfo);
    }

    @Transactional
    public Product createProduct(
            MarketMember seller,
            String sourceTypeCode,
            int sourceId,
            String name,
            String description,
            long price,
            long salePrice
    ) {
        return marketCreateProductUseCase.createProduct(
                seller,
                sourceTypeCode,
                sourceId,
                name,
                description,
                price,
                salePrice
        );
    }

    @Transactional(readOnly = true)
    public long productsCount() {
        return marketQueryService.countProducts();
    }

    @Transactional(readOnly = true)
    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketQueryService.findMemberByUsername(username);
    }
}
