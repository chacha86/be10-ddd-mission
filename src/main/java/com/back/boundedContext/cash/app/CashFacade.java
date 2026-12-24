package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.app.usecase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.usecase.CashSyncUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;

import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class CashFacade {
    private final CashSyncUseCase cashSyncUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;

    @Transactional
    public RsData<CashWallet> createWallet(CashMember cashMember){
        return cashCreateWalletUseCase.create(cashMember);
    }

    @Transactional
    public RsData<CashMember> syncMember(MemberDto memberDto){
        return cashSyncUseCase.saveMember(memberDto);
    }
}
