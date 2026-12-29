package com.back.boundedContext.cash.out;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.cash.domain.CashWallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CashWalletRepository extends JpaRepository<CashWallet, Integer> {
    Optional<CashWallet> findByHolder(CashMember cashMember);

    Optional<CashWallet> findByHolderId(int holderId);

    <T> ScopedValue<T> findById(int id);
}
