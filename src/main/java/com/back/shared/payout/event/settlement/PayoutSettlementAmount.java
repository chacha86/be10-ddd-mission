package com.back.shared.payout.event.settlement;

public record PayoutSettlementAmount(
        PayoutSettlementCategory category,
        long amount
) {
}
