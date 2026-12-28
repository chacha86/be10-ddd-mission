package com.back.boundedContext.market.in.listener;

import com.back.boundedContext.market.app.facade.MarketFacade;
import com.back.shared.cash.event.CashOrderPaymentFailedEvent;
import com.back.shared.cash.event.CashOrderPaymentSucceededEvent;
import com.back.shared.market.event.MarketMemberCreatedEvent;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class MarketEventListener {

    private final MarketFacade marketFacade;

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberJoinedEvent(MemberJoinedEvent event) {
        marketFacade.syncMember(event.getMemberDto());
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberModifiedEvent(MemberModifiedEvent event) {
        marketFacade.syncMember(event.getMemberDto());
    }

    @EventListener
    @Transactional
    public void consumeMarketMemberCreatedEvent(MarketMemberCreatedEvent event) {
        marketFacade.createCart(event.getMarketMemberId());
    }

    @EventListener
    @Transactional
    public void consumeCashOrderPaymentSucceededEvent(CashOrderPaymentSucceededEvent event) {
        marketFacade.completePayment(event.orderId());
    }

    @EventListener
    @Transactional
    public void consumeCashOrderPaymentFailedEvent(CashOrderPaymentFailedEvent event) {
        marketFacade.cancelPayment(event.orderId());
    }
}
