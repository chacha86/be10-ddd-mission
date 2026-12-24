package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.CashMember;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class CashMemberDto {
    private final int id;
    private final String username;
    private final String nickname;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int activityScore;

    public CashMemberDto(CashMember member) {
        this(
                member.getId(),
                member.getUsername(),
                member.getNickname(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getActivityScore()
        );
    }
}
