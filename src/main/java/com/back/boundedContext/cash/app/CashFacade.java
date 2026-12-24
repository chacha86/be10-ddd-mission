package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.app.usecase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.usecase.CashCreditUseCase;
import com.back.boundedContext.cash.app.usecase.CashDebitUseCase;
import com.back.boundedContext.cash.app.usecase.CashSyncUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CashFacade {
    private final CashSyncUseCase cashSyncUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final CashCreditUseCase cashCreditUseCase;
    private final CashDebitUseCase cashDebitUseCase;
    private final CashMemberRepository cashMemberRepository;
    private final CashWalletRepository cashWalletRepository;


    @Transactional
    public RsData<CashWallet> createWallet(CashMember cashMember){
        return cashCreateWalletUseCase.create(cashMember);
    }

    @Transactional(readOnly = true)
    public Optional<CashMember> findMemberByUsername(String username) {
        return cashMemberRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public Optional<CashWallet> findWalletByHolder(CashMember holder) {
        return cashWalletRepository.findByHolder(holder);
    }

    @Transactional
    public RsData<CashMember> syncMember(MemberDto memberDto){
        return cashSyncUseCase.saveMember(memberDto);
    }
}
