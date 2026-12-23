package com.back.boundedContext.member.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.member.domain.MemberDto;
import com.back.shared.member.domain.SourceMember;
import com.back.shared.member.event.MemberModifiedEvent;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Table(name = "MEMBER_MEMBER")
@Getter
public class Member extends SourceMember {
    public Member(String username, String password, String nickname) {
        super(username, password, nickname);
    }

    public int increaseActivityScore(int addScore){
        setActivityScore(getActivityScore() + addScore);
        publishEvent(new MemberModifiedEvent(new MemberDto(this)));
        return getActivityScore();
    }
}