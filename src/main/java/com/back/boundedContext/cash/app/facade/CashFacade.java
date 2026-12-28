package com.back.boundedContext.cash.app.facade;

import com.back.boundedContext.cash.app.facade.command.PaymentRequestCommand;
import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.app.usecase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.usecase.CashSyncMemberUseCase;
import com.back.boundedContext.cash.app.usecase.WalletCreditUseCase;
import com.back.boundedContext.cash.domain.*;
import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CashFacade {

    private final CashSyncMemberUseCase cashSyncMemberUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final WalletCreditUseCase walletCreditUseCase;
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
        walletCreditUseCase.requestTossPayment(request);
    }

    @Transactional(readOnly = true)
    public Optional<Wallet> findById(int walletId) {
        return cashSupport.findById(walletId);
    }
}
