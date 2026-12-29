package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.app.usecase.*;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.global.rsData.RsData;
import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.cash.dto.WalletDto;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CashFacade {
    private final CashSyncMemberUseCase cashSyncMemberUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final CashSupport cashSupport;
    private final CashResponseOrderUseCase cashResponseOrderUseCase;
    private final CashPayoutPaymentUseCase cashPayoutPaymentUseCase;


    @Transactional
    public RsData<CashWallet> createWallet(CashMemberDto cashMemberDto){
        return cashCreateWalletUseCase.create(cashMemberDto);
    }

    @Transactional(readOnly = true)
    public Optional<CashMember> findMemberByUsername(String username) {
        return cashSupport.findMemberByUsername(username);
    }

    @Transactional(readOnly = true)
    public Optional<CashWallet> findWalletByHolder(CashMember holder) {
        return cashSupport.findWalletByHolder(holder);
    }

    @Transactional(readOnly = true)
    public WalletDto findWalletById(int holderId) {
        return cashSupport.findWalletById(holderId);
    }


    @Transactional
    public RsData<CashMember> syncMember(MemberDto memberDto){
        return cashSyncMemberUseCase.syncMember(memberDto);
    }

    @Transactional
    public void responseOrder(MarketOrderDto dto){
        cashResponseOrderUseCase.responseOrder(dto);
    }

    @Transactional
    public void payoutPayment(PayoutDto dto){
        cashPayoutPaymentUseCase.payment(dto);
    }
}
