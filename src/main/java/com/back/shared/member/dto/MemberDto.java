package com.back.shared.member.dto;

import com.back.boundedContext.member.domain.Member;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class MemberDto {

    private int id;
    private String username;
    private String nickname;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private int activityScore;

    public MemberDto(Member member) {
        this.id = member.getId();
        this.username = member.getUsername();
        this.nickname = member.getNickname();
        this.createDate = member.getCreateDate();
        this.modifyDate = member.getModifyDate();
        this.activityScore = member.getActivityScore();
    }

}
