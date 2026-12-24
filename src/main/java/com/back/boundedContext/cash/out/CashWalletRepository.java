package com.back.boundedContext.cash.out;

import com.back.boundedContext.cash.domain.CashWallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CashWalletRepository extends JpaRepository<CashWallet, Long> {
}
