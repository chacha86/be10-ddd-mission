package com.back.shared.member.dto;

import com.back.standard.HasModelTypeCode;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class MemberDto implements HasModelTypeCode {
    private int id;
    private String username;
    private String nickname;
    private int activityScore;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    public MemberDto(int id, String username, String nickname, int activityScore, LocalDateTime createDate, LocalDateTime modifyDate) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.activityScore = activityScore;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
    }

    @Override
    public String getModelTypeCode() {
        return "Member";
    }
}
