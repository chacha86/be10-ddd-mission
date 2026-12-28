package com.back.shared.market.dto;

import com.back.boundedContext.market.domain.MarketMember;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class MarketMemberDto {
    private int id;
    private String username;
    private String password;
    private String nickname;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private int activityScore;

    public MarketMemberDto(MarketMember member) {
        this (
            member.getId(),
            member.getUsername(),
            member.getPassword(),
            member.getNickname(),
            member.getCreateDate(),
            member.getModifyDate(),
            member.getActivityScore()
        );
    }
}
