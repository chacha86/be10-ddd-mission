package com.back.boundedContext.market.app.usecase.member;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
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
    public MarketMember syncMember(MemberDto memberDto) {
        boolean isNew = isNewMember(memberDto.getId());

        MarketMember saved = marketMemberRepository.save(MarketMember.of(memberDto));

        if (isNew)
            eventPublisher.publish(new MarketMemberCreatedEvent(memberDto.getId()));

        return saved;
    }

    private boolean isNewMember(int memberId) {
        return !marketMemberRepository.existsById(memberId);
    }
}
