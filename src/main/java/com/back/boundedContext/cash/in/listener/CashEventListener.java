package com.back.boundedContext.cash.in.listener;

import com.back.boundedContext.cash.app.facade.CashFacade;
import com.back.boundedContext.cash.app.facade.command.PaymentRequestCommand;
import com.back.shared.cash.event.CashMemberCreatedEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import com.back.shared.payout.event.settlement.PayoutCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class CashEventListener {

    private final CashFacade cashFacade;

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberJoinedEvent(MemberJoinedEvent event) {
        cashFacade.syncMember(event.getMemberDto());
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberModifiedEvent(MemberModifiedEvent event) {
        cashFacade.syncMember(event.getMemberDto());
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeCashMemberCreatedEvent(CashMemberCreatedEvent event) {
        cashFacade.createWallet(event.getCashMemberDto());
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeOrderPaymentRequestEvent(MarketOrderPaymentRequestedEvent event) {
        cashFacade.requestPgPayment(new PaymentRequestCommand(
                event.orderId(),
                event.buyerId(),
                event.pgPaymentAmount(),
                event.totalSalePrice()
        ));
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumePayoutCompletedEvent(PayoutCompletedEvent event) {
        cashFacade.completePayout(event.payoutId(), event.payeeId(), event.settlementAmount());
    }
}
