package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashCreditUseCase {
    private final CashWalletRepository cashWalletRepository;
    private final CashMemberRepository cashMemberRepository;
//
//    public RsData<CashWallet> credit(int id, int amount){
//        CashMember member = cashMemberRepository.findById(id).orElseThrow(() -> new DomainException("400-2", "지갑을 찾을 수 없습니다."));
//        CashWallet wallet = cashWalletRepository.findByHolder(member);
//        wallet.credit(amount);
//        return new RsData<>("201-5","%d원이 입금되었습니다.".formatted(amount), wallet);
//    }
}
