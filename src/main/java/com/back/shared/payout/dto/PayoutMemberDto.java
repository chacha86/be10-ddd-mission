package com.back.shared.payout.dto;

import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class PayoutMemberDto {
    private int id;
    private String username;
    private String nickname;
    private int activityScore;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    private PayoutMemberDto(int id, String username, String nickname, int activityScore, LocalDateTime createDate, LocalDateTime modifyDate) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.activityScore = activityScore;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
    }

    public static PayoutMemberDto of(MemberDto member) {
        return new PayoutMemberDto(
                member.getId(),
                member.getUsername(),
                member.getNickname(),
                member.getActivityScore(),
                member.getCreateDate(),
                member.getModifyDate()
        );
    }
}
