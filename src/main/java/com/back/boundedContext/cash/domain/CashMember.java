package com.back.boundedContext.cash.domain;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.entity.ReplicaMember;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Table(name = "CASH_MEMBER")
public class CashMember extends ReplicaMember {

    public CashMember(
            int id,
            String username,
            String password,
            String nickname,
            int activityScore,
            LocalDateTime createDate,
            LocalDateTime modifyDate
    ) {
        super(id, username, password, nickname, activityScore, createDate, modifyDate);
    }

    public static CashMember of(MemberDto memberDto) {
        return new CashMember(
                memberDto.getId(),
                memberDto.getUsername(),
                "",
                memberDto.getNickname(),
                memberDto.getActivityScore(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate()
        );
    }
}
