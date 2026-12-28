package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.support.MarketSupport;
import com.back.boundedContext.market.app.usecase.cart.CartCreateUseCase;
import com.back.boundedContext.market.app.usecase.member.MarketSyncMemberUseCase;
import com.back.boundedContext.market.app.usecase.order.CashCancelOrderPaymentUseCase;
import com.back.boundedContext.market.app.usecase.order.CashCompleteOrderPaymentUseCase;
import com.back.boundedContext.market.app.usecase.order.CreateOrderUseCase;
import com.back.boundedContext.market.app.usecase.order.TossPaymentConfirmUseCase;
import com.back.boundedContext.market.app.usecase.order.command.PaymentConfirmCommand;
import com.back.boundedContext.market.app.usecase.order.response.PaymentConfirmationResult;
import com.back.boundedContext.market.app.usecase.product.ProductCreateUseCase;
import com.back.boundedContext.market.app.usecase.product.command.ProductCreateCommand;
import com.back.boundedContext.market.domain.*;
import com.back.boundedContext.market.out.toss.executor.TossPaymentExecutor;
import com.back.global.exception.DomainException;
import com.back.shared.cash.out.CashApiClient;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarketFacade {

    private final CashCompleteOrderPaymentUseCase cashCompleteOrderPaymentUseCase;
    private final CashCancelOrderPaymentUseCase cashCancelOrderPaymentUseCase;
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final ProductCreateUseCase productCreateUseCase;
    private final CreateOrderUseCase createOrderUseCase;
    private final CartCreateUseCase cartCreateUseCase;
    private final MarketSupport marketSupport;
    private final TossPaymentConfirmUseCase tossPaymentConfirmUseCase;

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

    public void createCart(int marketMemberId) {
        cartCreateUseCase.create(marketMemberId);
    }

    public Optional<Cart> findCartByBuyer(MarketMember user1Member) {
        return marketSupport.findCartByBuyer(user1Member);
    }

    public Optional<Product> findProductById(int id) {
        return marketSupport.findProductById(id);
    }

    public Order createOrder(Cart cart) {
        return createOrderUseCase.create(cart);
    }

    public long ordersCount() {
        return marketSupport.ordersCount();
    }

    public void completePayment(int orderId) {
        cashCompleteOrderPaymentUseCase.completePayment(orderId);
    }

    public void cancelPayment(int orderId) {
        cashCancelOrderPaymentUseCase.failurePayment(orderId);
    }

    public Optional<Order> findOrderById(int orderId) {
        return marketSupport.findOrderById(orderId);
    }

    public void requestPayment(Order order, BigDecimal pgPaymentAmount) {
        order.requestPayment(pgPaymentAmount);
    }

    @Transactional
    public PaymentConfirmationResult requestTossPayment(int orderId, PaymentConfirmCommand command) {
        return tossPaymentConfirmUseCase.requestTossPayment(orderId, command);
    }
}
