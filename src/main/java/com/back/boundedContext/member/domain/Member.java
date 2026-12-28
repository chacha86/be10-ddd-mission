package com.back.boundedContext.member.domain;

import com.back.shared.member.domain.SourceMember;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.event.MemberModifiedEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Table(name = "MEMBER_MEMBER")
public class Member extends SourceMember {

    public Member(String username, String password, String nickname) {
        super(username, password, nickname);
    }

    public int increaseActivityScore(int amount){
        setActivityScore(getActivityScore() + amount);

        if(amount > 0) {
            publishEvent(new MemberModifiedEvent(toDto()));
        }

        return getActivityScore();
    }

    public MemberDto toDto(){
        return new MemberDto(
                getId(),
                getCreateDate(),
                getModifyDate(),
                getNickname(),
                getUsername(),
                getActivityScore()
        );
    }
}