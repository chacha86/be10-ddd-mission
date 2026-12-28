package com.back.boundedContext.member.domain;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.entity.SourceMember;
import com.back.shared.member.event.MemberModifiedEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MEMBER_MEMBER")
@NoArgsConstructor
public class Member extends SourceMember {

    public Member(String username, String password, String nickname) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
    }

    public int increaseActivityScore(int amount) {
        this.activityScore += amount;
        publishEvent(new MemberModifiedEvent(toDto()));
        return this.activityScore;
    }

    public MemberDto toDto() {
        return new MemberDto(getId(), getUsername(), getNickname(), getActivityScore(), getCreateDate(), getModifyDate());
    }
}