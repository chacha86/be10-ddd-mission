package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.MarketMemberDto;
import com.back.shared.market.event.MarketMemberCreatedEvent;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MarketSyncMemberUseCase {

    private final MarketMemberRepository marketMemberRepository;
    private final EventPublisher eventPublisher;

    @Transactional
    public MarketMember syncMember(MemberDto member) {
        MarketMember marketMember = new MarketMember(
                member.getId(),
                member.getUsername(),
                "",
                member.getNickname(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getActivityScore()
        );

        boolean isNew = !marketMemberRepository.existsById(marketMember.getId());
        MarketMember savedMember = marketMemberRepository.save(marketMember);

        if (isNew) {
            eventPublisher.publish(new MarketMemberCreatedEvent(new MarketMemberDto(savedMember)));
        }
        return savedMember;
    }
}
