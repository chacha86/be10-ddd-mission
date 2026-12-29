package com.back.shared.payout.event;

public record PayoutCompletedEvent(
    int payeeId,
    long amount
) {
}
