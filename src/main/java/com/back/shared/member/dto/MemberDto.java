package com.back.shared.member.dto;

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
}
