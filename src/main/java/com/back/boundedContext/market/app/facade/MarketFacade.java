package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.service.MarketQueryService;
import com.back.boundedContext.market.app.useCase.*;
import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.domain.entity.Product;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.MarketMemberInfo;
import com.back.shared.market.dto.OrderItemInfo;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.springframework.transaction.annotation.Propagation.NOT_SUPPORTED;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MarketFacade {

    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final MarketQueryService marketQueryService;
    private final MarketCreateProductUseCase marketCreateProductUseCase;
    private final MarketCreateCartUseCase marketCreateCartUseCase;
    private final MarketCreateOrderUseCase marketCreateOrderUseCase;
    private final MarketRequestOrderPaymentUseCase marketRequestOrderPaymentUseCase;
    private final MarketCompleteOrderPaymentUseCase marketCompleteOrderPaymentUseCase;
    private final MarketCancelOrderRequestPaymentUseCase marketCancelOrderRequestPaymentUseCase;
    private final MarketConfirmOrderPaymentUseCase marketConfirmOrderPaymentUseCase;
    private final MarketGetOrderItemsUseCase orderGetItemUseCase;

    @Transactional(propagation = NOT_SUPPORTED)
    public void confirmPayment(
            int id, String paymentKey, String orderId, long amount
    ) {
        marketConfirmOrderPaymentUseCase.confirmPayment(
                id, paymentKey, orderId, amount
        );
    }

    @Transactional(readOnly = true)
    public Optional<Order> findOrderById(int id) {
        return marketQueryService.findOrderById(id);
    }

    @Transactional
    public void requestPayment(Order order, long pgPaymentAmount) {
        marketRequestOrderPaymentUseCase.requestPayment(order, pgPaymentAmount);
    }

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

    public long productsCount() {
        return marketQueryService.countProducts();
    }

    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketQueryService.findMemberByUsername(username);
    }

    @Transactional
    public void completeOrderPayment(int orderId) {
        marketCompleteOrderPaymentUseCase.completePayment(orderId);
    }

    @Transactional
    public void cancelOrderRequestPayment(int orderId) {
        marketCancelOrderRequestPaymentUseCase.cancelRequestPayment(orderId);
    }

    public List<OrderItemInfo> getOrderItems(int orderId) {
        return orderGetItemUseCase.getItems(orderId);
    }
}
