package com.back.shared.market.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public class MarketMemberCreatedEvent {
    @Getter private int marketMemberId;
}
