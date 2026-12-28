package com.back.shared.payout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class PayoutMemberDto {
    private final int id;
    private final String username;
    private final String nickname;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int activityScore;
}
