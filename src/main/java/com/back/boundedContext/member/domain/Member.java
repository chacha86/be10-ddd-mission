package com.back.boundedContext.member.domain;

import com.back.shared.member.domain.SourceMember;
import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.event.MemberModifiedEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Getter
@Table(name = "MEMBER_MEMBER")
public class Member extends SourceMember {
    public Member(String username, String password, String nickname) {
        super(username, password, nickname);
    }

    /**
     * 회원의 활동 점수를 입력받은 만큼 증가시킵니다.
     *
     * @param score 추가할 활동 점수
     * @return 합산 후 회원의 활동 점수
     */
    public int increaseActivityScore(int score) {
        if(score < 0) return getActivityScore();

        setActivityScore(getActivityScore() + score);
        publishEvent(
                new MemberModifiedEvent(
                        new MemberDto(this)
                )
        );

        return getActivityScore();
    }
}