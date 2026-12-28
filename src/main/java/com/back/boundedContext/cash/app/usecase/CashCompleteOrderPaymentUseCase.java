package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.domain.CashLog;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.dto.OrderDto;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCompleteOrderPaymentUseCase {
    private final CashSupport cashSupport;
    private final EventPublisher eventPublisher;

    public void handle(MarketOrderPaymentRequestedEvent event) {
        OrderDto order = event.getOrderDto();
        Wallet buyerWallet = cashSupport.findWalletByHolderId(order.getCustomerId()).orElseThrow();
        Wallet holdingWallet = cashSupport.findHoldingWallet().orElseThrow();
        long pgPaymentAmount = event.getPgPaymentAmount();

        if (pgPaymentAmount > 0) {
            buyerWallet.credit(pgPaymentAmount, CashLog.EventType.충전__PG결제_토스페이먼츠, "Order", order.getId());
        }

        long amountDue = order.getSalePrice();
        boolean canPay = buyerWallet.getBalance() >= amountDue;

        if (canPay) {
            buyerWallet.debit(amountDue, CashLog.EventType.사용__주문결제, "Order", order.getId());
            holdingWallet.credit(amountDue, CashLog.EventType.임시보관__주문결제, "Order", order.getId());
            eventPublisher.publish(new CashOrderPaymentSucceededEvent(order, pgPaymentAmount));
        } else {
            eventPublisher.publish(new CashOrderPaymentFailedEvent(
                    "400-1",
                    "충전은 완료했지만 %d번 주문을 결제완료처리를 하기에는 예치금이 부족합니다.".formatted(order.getId()),
                    order,
                    pgPaymentAmount,
                    amountDue - buyerWallet.getBalance()
                )
            );
        }
    }
}
