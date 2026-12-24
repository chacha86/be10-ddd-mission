package com.back.shared.market.event;

import com.back.shared.market.dto.MarketMemberInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class MarketMemberCreatedEvent {

    private final MarketMemberInfo memberInfo;
}