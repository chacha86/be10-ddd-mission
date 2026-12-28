package com.back.boundedContext.cash.app.facade;

import com.back.boundedContext.cash.app.service.CashQueryService;
import com.back.boundedContext.cash.app.useCase.CashCompleteOrderPaymentUseCase;
import com.back.boundedContext.cash.app.useCase.CashCreateWalletUseCase;
import com.back.boundedContext.cash.app.useCase.CashSyncMemberUseCase;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.shared.cash.dto.CashMemberInfo;
import com.back.shared.cash.dto.WalletInfo;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CashFacade {

    private final CashQueryService cashQueryService;
    private final CashSyncMemberUseCase cashSyncMemberUseCase;
    private final CashCreateWalletUseCase cashCreateWalletUseCase;
    private final CashCompleteOrderPaymentUseCase cashCompleteOrderPaymentUseCase;

    @Transactional
    public CashMember syncMember(MemberInfo memberInfo) {
        return cashSyncMemberUseCase.syncMember(memberInfo);
    }

    @Transactional
    public Wallet createWallet(CashMemberInfo holder) {
        return cashCreateWalletUseCase.createWallet(holder);
    }

    public Optional<CashMember> findMemberByUsername(String username) {
        return cashQueryService.findMemberByUsername(username);
    }

    public Optional<Wallet> findWalletByHolder(CashMember holder) {
        return cashQueryService.findWalletByHolder(holder);
    }

    public WalletInfo findWalletByHolderId(int holderId) {

        Wallet wallet = cashQueryService.findWalletByHolderId(holderId)
                .orElseThrow();

        return new WalletInfo(wallet);
    }

    @Transactional
    public void completeOrderPayment(OrderInfo orderInfo, long pgPaymentAmount) {
        cashCompleteOrderPaymentUseCase.completeOrderPayment(
                orderInfo,
                pgPaymentAmount
        );
    }
}
