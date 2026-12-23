package com.back.boundedContext.cash.domain;

import com.back.shared.member.domain.ReplicaMember;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CASH_MEMBER")
@NoArgsConstructor
@Getter
public class CashMember extends ReplicaMember {
    @Column(unique = true)
    private String username;
    private String password;
    private String nickname;
    private int activityScore;
}
