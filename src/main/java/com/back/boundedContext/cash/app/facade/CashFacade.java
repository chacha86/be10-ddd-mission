package com.back.boundedContext.cash.app.facade;

import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.app.useCase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.useCase.CashSynncUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CashFacade {

    private final CashSupport cashSupport;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final CashSynncUseCase cashSynncUseCase;

    @Transactional
    public Wallet createWallet(CashMember holder) {
        return cashCreateWalletUseCase.createWallet(holder);
    }

    @Transactional
    public CashMember syncMember(MemberDto member) {
        return cashSynncUseCase.syncMember(member);
    }


    @Transactional(readOnly = true)
    public Optional<CashMember> findMemberByUsername(String username) {
        return cashSupport.findMemberByUsername(username);
    }

    @Transactional(readOnly = true)
    public Optional<Wallet> findWalletByHolder(CashMember holder) {
        return cashSupport.findWalletByHolder(holder);
    }
}
