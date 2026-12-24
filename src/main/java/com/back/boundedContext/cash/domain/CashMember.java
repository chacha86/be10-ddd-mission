package com.back.boundedContext.cash.domain;

import com.back.shared.member.domain.ReplicaMember;
import com.back.shared.member.dto.MemberInfo;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "CASH_MEMBER")
@Getter
@NoArgsConstructor
public class CashMember extends ReplicaMember {

    public CashMember(MemberInfo memberInfo) {
        super(memberInfo);
    }
}
