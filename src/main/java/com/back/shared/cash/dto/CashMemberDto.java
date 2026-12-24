package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.member.domain.Member;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class CashMemberDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final String nickname;
    private final String username;
    private final int activityScore;

    public CashMemberDto(CashMember member){
        id = member.getId();
        createDate = member.getCreateDate();
        modifyDate = member.getModifyDate();
        nickname = member.getNickname();
        username = member.getUsername();
        activityScore = member.getActivityScore();
    }
}
