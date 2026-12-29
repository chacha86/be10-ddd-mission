package com.back.boundedContext.cash.app.useCase;

import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.domain.CashLog;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.dto.OrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCompleteOrderPaymentUseCase {
    private final CashSupport cashSupport;
    private final EventPublisher eventPublisher;

    //marketorderpayment요구 - casheventlisten해서 cashfacade->usecase
    public void completeOrderPayment(OrderDto order, long pgPaymentAmount) {
       //구매자 (돈 보냄)
        Wallet customerWallet = cashSupport.findWalletByHolderId(order.getCustomerId()).get();
        //홀딩함. -> 환불 가능 기간 지난 후 주려고. -모아놓는 곳 : cashpolicy 지정
        Wallet holdingWallet = cashSupport.findHoldingWallet().get();

        //pgPaymentAmount: 추가로 토스로  충전하는 양  양.
        if (pgPaymentAmount > 0) {
            customerWallet.credit(
                    pgPaymentAmount,
                    CashLog.EventType.충전__PG결제_토스페이먼츠,
                    order.getModelTypeCode(),
                    order.getId()
            );
        }

        boolean canPay = customerWallet.getBalance() >= order.getSalePrice();

        if (canPay) {
            customerWallet.debit(
                    order.getSalePrice(),
                    CashLog.EventType.사용__주문결제,
                    order.getModelTypeCode(),
                    order.getId()
            );

            holdingWallet.credit(
                    order.getSalePrice(),
                    CashLog.EventType.임시보관__주문결제,
                    order.getModelTypeCode(),
                    order.getId()
            );

            eventPublisher.publish(
                    new CashOrderPaymentSucceededEvent(
                            order,
                            pgPaymentAmount
                    )
            );
        } else { //돈 부족해 살 수 없음
            eventPublisher.publish(
                    new CashOrderPaymentFailedEvent(
                            "400-1",
                            "충전은 완료했지만 %d번 주문을 결제완료처리를 하기에는 예치금이 부족합니다.".formatted(order.getId()),
                            order,
                            pgPaymentAmount,
                            order.getSalePrice() - customerWallet.getBalance()
                    )
            );
        }
    }
}