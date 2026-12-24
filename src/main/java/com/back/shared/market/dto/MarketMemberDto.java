package com.back.shared.market.dto;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.market.domain.MarketMember;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class MarketMemberDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final String nickname;
    private final String username;
    private final int activityScore;

    public MarketMemberDto(MarketMember member){
        id = member.getId();
        createDate = member.getCreateDate();
        modifyDate = member.getModifyDate();
        nickname = member.getNickname();
        username = member.getUsername();
        activityScore = member.getActivityScore();
    }
}
