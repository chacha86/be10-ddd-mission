package com.back.boundedContext.cash.app;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.cash.out.repository.CashMemberRepository;
import com.back.boundedContext.cash.out.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CashSupport {

    private final WalletRepository walletRepository;
    private final CashMemberRepository cashMemberRepository;

    public Wallet findByHolder(CashMember holder) {
        return walletRepository.findByHolder(holder);
    }

    @Transactional(readOnly = true)
    public Optional<CashMember> findByUsername(String username) {
        return cashMemberRepository.findByUsername(username);
    }
}
