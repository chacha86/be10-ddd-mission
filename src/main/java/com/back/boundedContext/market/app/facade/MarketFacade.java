package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.service.MarketQueryService;
import com.back.boundedContext.market.app.useCase.MarketCreateCartUseCase;
import com.back.boundedContext.market.app.useCase.MarketCreateOrderUseCase;
import com.back.boundedContext.market.app.useCase.MarketCreateProductUseCase;
import com.back.boundedContext.market.app.useCase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.domain.entity.Product;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberInfo;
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
    private final MarketCreateCartUseCase marketCreateCartUseCase;
    private final MarketCreateOrderUseCase marketCreateOrderUseCase;

    @Transactional
    public RsData<Cart> createCart(MarketMemberInfo memberInfo) {
        return marketCreateCartUseCase.createCart(memberInfo);
    }

    @Transactional
    public MarketMember syncMember(MemberInfo memberInfo) {
        return marketSyncMemberUseCase.syncMember(memberInfo);
    }

    public long ordersCount() {
        return marketQueryService.countOrders();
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

    @Transactional
    public RsData<Order> createOrder(Cart cart) {
        return marketCreateOrderUseCase.createOrder(cart);
    }

    public Optional<Cart> findCartByBuyer(MarketMember buyer) {
        return marketQueryService.findCartByBuyer(buyer);
    }

    public Optional<Product> findProductById(int id) {
        return marketQueryService.findProductById(id);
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
