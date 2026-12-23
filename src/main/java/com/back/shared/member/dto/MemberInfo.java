package com.back.shared.member.dto;

import com.back.boundedContext.member.domain.Member;
import com.back.shared.member.domain.SourceMember;

import java.time.LocalDateTime;

public record MemberInfo(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        String username,
        String nickname,
        int activityScore
) {
    public static MemberInfo fromMember(SourceMember member) {
        return new MemberInfo(
                member.getId(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getUsername(),
                member.getNickname(),
                member.getActivityScore()
        );
    }

}