package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.support.MarketSupport;
import com.back.boundedContext.market.app.usecase.cart.CartCreateUseCase;
import com.back.boundedContext.market.app.usecase.member.MarketSyncMemberUseCase;
import com.back.boundedContext.market.app.usecase.order.CashCancelOrderPaymentUseCase;
import com.back.boundedContext.market.app.usecase.order.CashCompleteOrderPaymentUseCase;
import com.back.boundedContext.market.app.usecase.order.CreateOrderUseCase;
import com.back.boundedContext.market.app.usecase.order.command.PaymentConfirmCommand;
import com.back.boundedContext.market.app.usecase.order.response.PaymentConfirmationResult;
import com.back.boundedContext.market.app.usecase.product.ProductCreateUseCase;
import com.back.boundedContext.market.app.usecase.product.command.ProductCreateCommand;
import com.back.boundedContext.market.domain.*;
import com.back.boundedContext.market.out.toss.executor.TossPaymentExecutor;
import com.back.global.exception.DomainException;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.cash.out.CashApiClient;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class MarketFacade {

    private final CashCompleteOrderPaymentUseCase cashCompleteOrderPaymentUseCase;
    private final CashCancelOrderPaymentUseCase cashCancelOrderPaymentUseCase;
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;
    private final ProductCreateUseCase productCreateUseCase;
    private final CreateOrderUseCase createOrderUseCase;
    private final CartCreateUseCase cartCreateUseCase;
    private final MarketSupport marketSupport;
    private final TossPaymentExecutor tossPaymentExecutor;

    private final CashApiClient cashApiClient;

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
        Order order = findOrder(orderId);
        BigDecimal walletBalance = cashApiClient.getWalletById(order.getBuyerId()).balance();

        validateOrderStatus(order);
        validateOrder(order, walletBalance, command);
        PaymentExecutionResult result = tossPaymentExecutor.execute(command);
        PaymentConfirmationResult confirmationResult = new PaymentConfirmationResult(result.paymentStatus(), result.getOrderFailure());

        if (confirmationResult.getStatus().equals(OrderStatus.SUCCESS))
            order.requestPayment(BigDecimal.valueOf(command.amount()));

        return confirmationResult;
    }

    private Order findOrder(int orderId) {
        return marketSupport.findOrderById(orderId)
                .orElseThrow(() -> new DomainException("501", "없는 주문입니다. orderId = " + orderId));
    }

    private static void validateOrder(Order order, BigDecimal walletBalance, PaymentConfirmCommand command) {
        if (order.getTotalSalePrice() > walletBalance.longValueExact() + command.amount())
            throw new DomainException("400-4", "결제를 완료하기에 결제 금액이 부족합니다.");

        if (order.getId() != Integer.parseInt(command.orderId().split("-", 3)[1]))
            throw new DomainException("400-5", "주문번호가 일치하지 않습니다.");
    }

    private void validateOrderStatus(Order order) {
        if (order.isCanceled())
            throw new DomainException("400-1", "이미 취소된 주문입니다.");

        if (order.isExecuting())
            throw new DomainException("400-2", "이미 결제 진행중인 주문입니다.");

        if (order.isPaid())
            throw new DomainException("400-3", "이미 결제된 주문입니다.");
    }
}
