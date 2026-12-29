package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashPolicy;
import com.back.boundedContext.cash.domain.CashWallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.CashWalletRepository;
import com.back.global.exception.DomainException;
import com.back.shared.cash.dto.WalletDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CashSupport {
    private final CashMemberRepository cashMemberRepository;
    private final CashWalletRepository cashWalletRepository;

    public Optional<CashMember> findMemberByUsername(String username) {
        return cashMemberRepository.findByUsername(username);
    }

    public Optional<CashWallet> findWalletByHolder(CashMember holder) {
        return cashWalletRepository.findByHolder(holder);
    }

    public Optional<CashWallet> findWalletByHolderId(int holderId) {
        return cashWalletRepository.findByHolderId(holderId);
    }

    public WalletDto findWalletById(int holderId) {
        CashWallet wallet = cashWalletRepository.findByHolderId(holderId).orElseThrow(() -> new DomainException("404-5", "지갑을 찾을 수 없습니다."));
        return wallet.toDto();
    }

    public Optional<CashWallet> findHoldingWallet() {
        return cashWalletRepository.findByHolderId(CashPolicy.HOLDING_MEMBER_ID);
    }
}
