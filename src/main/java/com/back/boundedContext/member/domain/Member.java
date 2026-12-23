package com.back.boundedContext.member.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Getter
@Table(name = "MEMBER_MEMBER")
public class Member extends BaseIdAndTime {
    @Column(unique = true)
    private String username;
    private String password;
    private String nickname;
    private int activityScore;

    public Member(String username, String password, String nickname) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
    }

    /**
     * 회원의 활동 점수를 입력받은 만큼 증가시킵니다.
     *
     * @param score 추가할 활동 점수
     * @return 합산 후 회원의 활동 점수
     */
    public int increaseActivityScore(int score) {
        return this.activityScore += score;
    }
}