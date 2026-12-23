package com.back.boundedContext.cash.in.listener;

import com.back.boundedContext.cash.app.CashMemberFacade;
import com.back.boundedContext.cash.app.CashWalletFacade;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.member.event.MemberModifiedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class CashEventListener {

    private final CashMemberFacade cashMemberFacade;
    private final CashWalletFacade cashWalletFacade;

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberJoinedEvent(MemberJoinedEvent event) {
        CashMember cashMember = cashMemberFacade.syncMember(event.getMemberDto());
        cashWalletFacade.create(new Wallet(cashMember));
    }

    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW)
    public void consumeMemberModifiedEvent(MemberModifiedEvent event) {
        cashMemberFacade.syncMember(event.getMemberDto());
    }
}
