package com.back.shared.market.event;

import com.back.shared.market.dto.MarketMemberDto;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class MarketMemberCreatedEvent {
    private final MarketMemberDto member;
}
