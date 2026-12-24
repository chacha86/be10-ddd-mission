package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.market.app.useCase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MarketFacade {

    private final MarketSyncMemberUseCase marketSyncMemberUseCase;

    @Transactional
    public MarketMember syncMember(MemberInfo memberInfo) {
        return marketSyncMemberUseCase.syncMember(memberInfo);
    }

}
