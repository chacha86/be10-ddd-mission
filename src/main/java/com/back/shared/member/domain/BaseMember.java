package com.back.shared.member.domain;

import com.back.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static lombok.AccessLevel.PROTECTED;

@MappedSuperclass
@Getter
@Setter(value = PROTECTED)
//회원 필드 보호. 초기값 이후, 접근 가능해야 함.. (Member 측에서 더 이상 접근 불가하니)
@NoArgsConstructor
public abstract class BaseMember extends BaseEntity {

    @Column(unique = true)
    private String username;
    private String password;
    private String nickname;
    private int activityScore;

    public BaseMember(String username, String password, String nickname,int activityScore) {
        this.username = username;
        this.password = password;
        this.nickname = nickname;
        this.activityScore=activityScore;
    }

}
