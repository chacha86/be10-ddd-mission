package com.back.boundedContext.cash.app.useCase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.cash.out.CashMemberRepository;
import com.back.boundedContext.cash.out.WalletRepository;
import com.back.shared.cash.dto.CashMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashCreateWalletUseCase {

    private final CashMemberRepository cashMemberRepository;
    private final WalletRepository walletRepository;

    @Transactional
    public Wallet createWallet(CashMemberDto holder) {
        CashMember _member = cashMemberRepository.getReferenceById(holder.getId());
        Wallet wallet = new Wallet(_member);

        return walletRepository.save(wallet);
    }
}
