package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashLog;
import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.global.exception.DomainException;
import com.back.shared.payout.dto.PayoutDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashPayoutPaymentUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final CashWalletRepository cashWalletRepository;

    public void payment(PayoutDto dto){
        CashMember member = cashMemberRepository.findById(dto.getReciverId()).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
        CashWallet wallet = cashWalletRepository.findByHolder(member).orElseThrow(() -> new DomainException("404-4","지갑을 찾을 수 없습니다."));
        CashWallet holderWallet = cashWalletRepository.findByHolderId(2).orElseThrow(() -> new DomainException("404-4","지갑을 찾을 수 없습니다."));
        if(member.getId() == 1){
            wallet.credit(dto.getTotalPrice(), CashLog.EventType.정산수령__상품판매_수수료, dto.getModelTypeCode(), dto.getPayoutId());
            holderWallet.debit(dto.getTotalPrice(), CashLog.EventType.정산지급__상품판매_수수료, dto.getModelTypeCode(), dto.getPayoutId());
        }else{
            wallet.credit(dto.getTotalPrice(), CashLog.EventType.정산수령__상품판매_대금, dto.getModelTypeCode(), dto.getPayoutId());
            holderWallet.debit(dto.getTotalPrice(), CashLog.EventType.정산지급__상품판매_대금, dto.getModelTypeCode(), dto.getPayoutId());
        }


    }
}
