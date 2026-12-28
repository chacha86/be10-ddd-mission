package com.back.shared.cash.dto;

import java.math.BigDecimal;

public record WalletDto(
        int id,
        BigDecimal balance
) {
}
