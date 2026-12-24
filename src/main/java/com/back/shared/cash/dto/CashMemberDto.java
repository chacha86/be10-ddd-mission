package com.back.shared.cash.dto;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CashMemberDto {
    private int id;
    private String username;
    private String nickname;
    private int activityScore;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    private CashMemberDto(int id, String username, String nickname, int activityScore, LocalDateTime createDate, LocalDateTime modifyDate) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.activityScore = activityScore;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
    }

    public static CashMemberDto of(MemberDto member) {
        return new CashMemberDto(
                member.getId(),
                member.getUsername(),
                member.getNickname(),
                member.getActivityScore(),
                member.getCreateDate(),
                member.getModifyDate()
        );
    }

    public CashMember toCashMember() {
        return new CashMember(
                this.getId(),
                this.getUsername(),
                "",
                this.getNickname(),
                this.getActivityScore(),
                this.getCreateDate(),
                this.getModifyDate()
        );
    }
}
