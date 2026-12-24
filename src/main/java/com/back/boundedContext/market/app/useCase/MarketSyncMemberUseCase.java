package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MarketSyncMemberUseCase {

    private final MarketMemberRepository marketMemberRepository;

    @Transactional
    public MarketMember syncMember(MemberInfo memberInfo) {
        return marketMemberRepository.save(
                new MarketMember(memberInfo)
        );
    }
}
