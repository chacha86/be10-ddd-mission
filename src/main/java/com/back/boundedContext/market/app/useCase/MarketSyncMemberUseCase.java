package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.MarketMemberInfo;
import com.back.shared.market.event.MarketMemberCreatedEvent;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MarketSyncMemberUseCase {

    private final MarketMemberRepository marketMemberRepository;
    private final EventPublisher eventPublisher;

    public MarketMember syncMember(MemberInfo memberInfo) {
        boolean isNew = !marketMemberRepository.existsById(memberInfo.id());

        MarketMember marketMember = marketMemberRepository.save(
                new MarketMember(memberInfo)
        );

        if (isNew) {
            eventPublisher.publish(
                    new MarketMemberCreatedEvent(
                            new MarketMemberInfo(marketMember)
                    )
            );
        }

        return marketMember;
    }
}