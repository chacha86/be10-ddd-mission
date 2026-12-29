package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.app.facade.command.PaymentRequestCommand;
import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.domain.CashPolicy;
import com.back.boundedContext.cash.domain.Entry;
import com.back.boundedContext.cash.domain.EventType;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.ModelTypeCodes;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static com.back.boundedContext.cash.domain.EventType.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CashWalletCreditUseCase {

    private final CashSupport cashSupport;
    private final EventPublisher eventPublisher;

    public void requestTossPayment(PaymentRequestCommand command) {
        Wallet buyerWallet = getWallet(command.buyerId());

        if (!isCanPay(buyerWallet, command)) {
            publishPaymentFailed(command);
            return;
        }

        chargePgPayment(buyerWallet, command);
        holdOrderPayment(buyerWallet, command);
        publishPaymentSucceeded(command);
    }

    private static boolean isCanPay(Wallet buyerWallet, PaymentRequestCommand command) {
        return buyerWallet.canPay(command.totalSalePrice().subtract(command.pgPaymentAmount()));
    }

    private Wallet getWallet(int memberId) {
        return cashSupport
                .findById(memberId)
                .orElseThrow(() -> new IllegalStateException("지갑이 없습니다. cashMemberId = " + memberId));
    }

    private void chargePgPayment(Wallet buyerWallet, PaymentRequestCommand command) {
        if (command.pgPaymentAmount().signum() <= 0)
            return;

        buyerWallet.credit(orderEntry(CREDIT_PG_TOSS, command.pgPaymentAmount(), command.orderId()));
    }

    private void holdOrderPayment(Wallet buyerWallet, PaymentRequestCommand command) {
        Wallet holderWallet = getWallet(CashPolicy.HOLDER_ID);

        buyerWallet.debit(orderEntry(
                DEBIT_ORDER_PAY, command.totalSalePrice(), command.orderId()));

        holderWallet.credit(orderEntry(
                TEMPORARY_WALLET_ORDER_PAY, command.totalSalePrice(), command.orderId()));
    }

    private Entry orderEntry(EventType eventType, BigDecimal amount, int orderId) {
        return Entry.builder()
                .eventType(eventType)
                .amount(amount)
                .relTypeCode(ModelTypeCodes.ORDER)
                .relId(orderId)
                .build();
    }

    private void publishPaymentFailed(PaymentRequestCommand command) {
        eventPublisher.publish(new CashOrderPaymentFailedEvent(
                command.orderId(), "400-1", "잔액 부족"
        ));
    }

    private void publishPaymentSucceeded(PaymentRequestCommand command) {
        eventPublisher.publish(new CashOrderPaymentSucceededEvent(
                command.orderId(), command.pgPaymentAmount()
        ));
    }
}
