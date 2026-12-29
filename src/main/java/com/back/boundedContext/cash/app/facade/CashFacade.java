package com.back.boundedContext.cash.app.facade;

import com.back.boundedContext.cash.app.facade.command.PaymentRequestCommand;
import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.app.usecase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.usecase.CashPayoutCompletedUseCase;
import com.back.boundedContext.cash.app.usecase.CashSyncMemberUseCase;
import com.back.boundedContext.cash.app.usecase.CashWalletCreditUseCase;
import com.back.boundedContext.cash.domain.*;
import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.event.settlement.PayoutSettlementAmount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CashFacade {

    private final CashSyncMemberUseCase cashSyncMemberUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final CashWalletCreditUseCase cashWalletCreditUseCase;
    private final CashPayoutCompletedUseCase cashPayoutCompletedUseCase;
    private final CashSupport cashSupport;

    public CashMember syncMember(MemberDto memberDto) {
        return cashSyncMemberUseCase.syncMember(memberDto);
    }

    public Wallet createWallet(CashMemberDto cashMemberDto) {
        return cashCreateWalletUseCase.create(cashMemberDto);
    }

    public Optional<Wallet> findByHolder(CashMember holder) {
        return cashSupport.findByHolder(holder);
    }

    public Optional<CashMember> findByUsername(String username) {
        return cashSupport.findByUsername(username);
    }

    @Transactional
    public void requestPgPayment(PaymentRequestCommand request) {
        cashWalletCreditUseCase.requestTossPayment(request);
    }

    @Transactional(readOnly = true)
    public Optional<Wallet> findById(int walletId) {
        return cashSupport.findById(walletId);
    }

    @Transactional
    public void completePayout(int payoutId, int payeeId, List<PayoutSettlementAmount> settlementAmount) {
        cashPayoutCompletedUseCase.completePayout(payoutId, payeeId, settlementAmount);
    }
}
