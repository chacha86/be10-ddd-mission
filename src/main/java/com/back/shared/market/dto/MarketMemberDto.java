package com.back.shared.market.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class MarketMemberDto {
    private int id;
    private String username;
    private String nickname;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private int activityScore;
}
