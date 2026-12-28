package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.app.service.MarketQueryService;
import com.back.boundedContext.market.out.TossPaymentsClient;
import com.back.global.exception.DomainException;
import com.back.shared.cash.out.CashApiClient;
import com.back.shared.market.dto.OrderInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketConfirmOrderPaymentUseCase {

    private final MarketQueryService marketQueryService;
    private final CashApiClient cashApiClient;
    private final TossPaymentsClient tossPaymentsClient;
    private final MarketRequestOrderPaymentUseCase marketRequestOrderPaymentUseCase;

    public void confirmPayment(int id, String paymentKey, String orderId, long amount) {

        OrderInfo orderInfo =
                marketQueryService.findPayableOrderInfo(id);

        validateOrderId(id, orderId);
        validatePaymentAmount(amount, orderInfo);

        tossPaymentsClient.confirmPayment(
                paymentKey, orderId, amount
        );

        marketRequestOrderPaymentUseCase
                .requestPayment(id, amount);

    }

    private void validatePaymentAmount(long amount, OrderInfo orderInfo) {
        long walletBalance = cashApiClient
                .getBalanceByHolderId(orderInfo.customerId());

        if (amount <= 0 || orderInfo.salePrice() > walletBalance + amount) {
            throw new DomainException(
                    "400-4", "결제 금액이 올바르지 않습니다."
            );
        }
    }

    private static void validateOrderId(int id, String orderId) {
        String[] orderIdParts = orderId.split("-", 3);

        if (orderIdParts.length != 3
                || !String.valueOf(id).equals(orderIdParts[1])) {
            throw new DomainException(
                    "400-5", "주문번호가 일치하지 않습니다."
            );
        }
    }
}
