package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.Wallet;

import java.time.LocalDateTime;

public record WalletInfo(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        int holderId,
        String holderName,
        long balance
) {
    public WalletInfo(Wallet wallet) {
        this(
                wallet.getId(),
                wallet.getCreateDate(),
                wallet.getModifyDate(),
                wallet.getHolder().getId(),
                wallet.getHolder().getUsername(),
                wallet.getBalance()
        );
    }
}