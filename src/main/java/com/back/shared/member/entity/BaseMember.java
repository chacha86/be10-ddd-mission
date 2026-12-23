package com.back.shared.member.entity;

import com.back.global.jpa.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass
public abstract class BaseMember extends BaseEntity {

    @Column(unique = true)
    protected String username;
    protected String password;
    protected String nickname;
    protected int activityScore;
}
