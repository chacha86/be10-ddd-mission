package com.back.boundedContext.cash.app.useCase;

import com.back.boundedContext.cash.app.service.CashQueryService;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCompleteOrderPaymentUseCase {

    private final CashQueryService cashQueryService;
    private final EventPublisher eventPublisher;

    public void handle(MarketOrderPaymentRequestedEvent event) {

        OrderInfo orderInfo = event.getOrderInfo();
        long pgPaymentAmount = event.getPgPaymentAmount();

        Wallet customerWallet = cashQueryService
                .findWalletByHolderId(orderInfo.customerId())
                .orElseThrow();

        Wallet holdingWallet = cashQueryService
                .findHoldingWallet()
                .orElseThrow();

        if (pgPaymentAmount > 0) {
            customerWallet.chargeByTossPaymentsForOrder(
                    pgPaymentAmount,
                    orderInfo.id()
            );
        }

        if (customerWallet.canPay(orderInfo.salePrice())) {
            customerWallet.payOrder(
                    orderInfo.salePrice(),
                    orderInfo.id()
            );

            holdingWallet.holdOrderPayment(
                    orderInfo.salePrice(),
                    orderInfo.id()
            );

            eventPublisher.publish(
                    new CashOrderPaymentSucceededEvent(
                            orderInfo,
                            pgPaymentAmount
                    )
            );

        } else {
            eventPublisher.publish(
                    new CashOrderPaymentFailedEvent(
                            "400-1",
                            "%d번 주문을 결제하기에는 예치금이 부족합니다."
                                    .formatted(orderInfo.id()),
                            orderInfo,
                            pgPaymentAmount,
                            orderInfo.salePrice() - customerWallet.getBalance()
                    )
            );
        }
    }
}