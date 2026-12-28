package com.back.boundedContext.payout.domain.entity;

import com.back.shared.member.domain.ReplicaMember;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.payout.dto.PayoutMemberInfo;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "PAYOUT_MEMBER")
@Getter
@NoArgsConstructor
public class PayoutMember extends ReplicaMember {

    public PayoutMember(MemberInfo memberInfo) {
        super(memberInfo);
    }

    public PayoutMemberInfo toInfo() {
        return new PayoutMemberInfo(
                getId(),
                getCreateDate(),
                getModifyDate(),
                getUsername(),
                getNickname(),
                getActivityScore()
        );
    }
}