package com.back.boundedContext.market.domain.entity;

import com.back.shared.member.domain.ReplicaMember;
import com.back.shared.member.dto.MemberInfo;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MARKET_MEMBER")
@NoArgsConstructor
@Getter
public class MarketMember extends ReplicaMember {

    public MarketMember(MemberInfo memberInfo) {
        super(memberInfo);
    }
}
