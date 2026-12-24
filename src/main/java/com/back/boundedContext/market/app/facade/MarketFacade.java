package com.back.boundedContext.market.app.facade;

import com.back.boundedContext.cash.app.support.CashSupport;
import com.back.boundedContext.cash.app.useCase.CashCreateWalletUseCase;
import com.back.boundedContext.market.app.useCase.MarketSyncMemberUseCase;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarketFacade {
    private final MarketSyncMemberUseCase marketSyncMemberUseCase;

    @Transactional
    public MarketMember syncMember(MemberDto member){
        return marketSyncMemberUseCase.syncMember(member);
    }

}
