package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.Wallet;

import java.math.BigDecimal;

public record WalletDto(
        int id,
        BigDecimal balance
) {

    public static WalletDto of(Wallet wallet) {
        return new WalletDto(wallet.getId(), wallet.getBalance());
    }
}
