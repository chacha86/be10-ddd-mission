package com.back.boundedContext.post.domain;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.entity.ReplicaMember;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "POST_MEMBER")
public class PostMember extends ReplicaMember {

    public PostMember(
            int id,
            String username,
            String password,
            String nickname,
            int activityScore,
            LocalDateTime createDate,
            LocalDateTime modifyDate
    ) {
        super(id, username, password, nickname, activityScore, createDate, modifyDate);
    }

    public static PostMember of(MemberDto memberDto) {
        return new PostMember(
                memberDto.getId(),
                memberDto.getUsername(),
                "",
                memberDto.getNickname(),
                memberDto.getActivityScore(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate()
        );
    }
}
