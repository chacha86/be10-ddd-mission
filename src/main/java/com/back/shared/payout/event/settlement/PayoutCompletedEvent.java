package com.back.shared.payout.event.settlement;

import java.util.List;

public record PayoutCompletedEvent(
        int payoutId,
        int payeeId,
        List<PayoutSettlementAmount> settlementAmount
) {
}
