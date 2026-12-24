package com.back.boundedContext.market.app;

import com.back.boundedContext.market.app.usecase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class MarketFacade {
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;

    public MarketFacade(MarketSyncMemberUseCase marketSyncMemberUseCase) {
        this.marketSyncMemberUseCase = marketSyncMemberUseCase;
    }

    @Transactional
    public RsData<MarketMember> syncMember(MemberDto memberDto){
        return marketSyncMemberUseCase.syncMember(memberDto);
    }
}
