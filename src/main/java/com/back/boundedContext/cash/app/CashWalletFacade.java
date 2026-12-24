package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.cash.out.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CashWalletFacade {

    private final WalletRepository walletRepository;

    public Wallet create(Wallet wallet) {
        return walletRepository.save(wallet);
    }

    public Wallet findByHolder(CashMember holder) {
        return walletRepository.findByHolder(holder);
    }
}
