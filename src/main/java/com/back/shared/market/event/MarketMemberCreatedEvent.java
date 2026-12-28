package com.back.shared.market.event;

import com.back.shared.market.dto.MarketMemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;

@AllArgsConstructor
@Getter
public class MarketMemberCreatedEvent {
    private final MarketMemberDto marketMemberDto;
}
