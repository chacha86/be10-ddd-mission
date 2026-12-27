package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.CashMember;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class CashMemberDto {

    private int id;
    private String username;
    private String nickname;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private int activityScore;

    public  CashMemberDto(CashMember cashMember) {
        this.id = cashMember.getId();
        this.username = cashMember.getUsername();
        this.nickname = cashMember.getNickname();
        this.createDate = cashMember.getCreateDate();
        this.modifyDate = cashMember.getModifyDate();
        this.activityScore = cashMember.getActivityScore();
    }
}
