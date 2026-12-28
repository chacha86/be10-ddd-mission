package com.back.boundedContext.market.app.usecase.order;

import com.back.boundedContext.market.app.support.MarketSupport;
import com.back.boundedContext.market.app.usecase.order.command.PaymentConfirmCommand;
import com.back.boundedContext.market.app.usecase.order.response.PaymentConfirmationResult;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.domain.OrderStatus;
import com.back.boundedContext.market.domain.PaymentExecutionResult;
import com.back.boundedContext.market.out.toss.executor.TossPaymentExecutor;
import com.back.global.exception.DomainException;
import com.back.shared.cash.out.CashApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TossPaymentConfirmUseCase {

    private final MarketSupport marketSupport;
    private final CashApiClient cashApiClient;
    private final TossPaymentExecutor tossPaymentExecutor;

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
