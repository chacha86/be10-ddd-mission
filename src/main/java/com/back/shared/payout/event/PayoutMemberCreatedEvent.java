package com.back.shared.payout.event;

import com.back.shared.payout.dto.PayoutMemberInfo;

public record PayoutMemberCreatedEvent(
        PayoutMemberInfo memberInfo
) {
}