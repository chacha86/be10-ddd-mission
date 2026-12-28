package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.shared.market.dto.MarketMemberDto;
import com.back.shared.market.event.MarketMemberCreatedEvent;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketSyncMemberUseCase {
  private final MarketMemberRepository marketMemberRepository;
  private final EventPublisher eventPublisher;

  public MarketMember syncMember(MemberDto memberDto) {

    boolean isNew = !marketMemberRepository.existsById(memberDto.getId());

    MarketMember marketMember = marketMemberRepository.save(
        new MarketMember(
            memberDto.getId(),
            memberDto.getCreateDate(),
            memberDto.getModifyDate(),
            memberDto.getUsername(),
            "",
            memberDto.getNickname(),
            memberDto.getActivityScore()
        )
    );

    if (isNew) {
      eventPublisher.publish(
          new MarketMemberCreatedEvent(
              new MarketMemberDto(marketMember)
          )
      );
    }

    return marketMember;
  }
}