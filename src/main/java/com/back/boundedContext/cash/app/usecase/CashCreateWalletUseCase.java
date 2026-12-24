package com.back.boundedContext.cash.app.usecase;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.Wallet;
import com.back.boundedContext.cash.out.repository.CashMemberRepository;
import com.back.boundedContext.cash.out.repository.WalletRepository;
import com.back.shared.cash.dto.CashMemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CashCreateWalletUseCase {

    private final WalletRepository walletRepository;
    private final CashMemberRepository cashMemberRepository;

    @Transactional
    public Wallet create(CashMemberDto cashMemberDto) {
        CashMember referenceMember = cashMemberRepository.getReferenceById(cashMemberDto.getId());
        return walletRepository.save(new Wallet(referenceMember));
    }
}
