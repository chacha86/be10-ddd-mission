package com.back.shared.member.dto;

import com.back.boundedContext.member.domain.Member;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class MemberDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final String nickname;
    private final String username;
    private final int activityScore;

    public MemberDto(Member member){
        id = member.getId();
        createDate = member.getCreateDate();
        modifyDate = member.getModifyDate();
        nickname = member.getNickname();
        username = member.getUsername();
        activityScore = member.getActivityScore();
    }
}
