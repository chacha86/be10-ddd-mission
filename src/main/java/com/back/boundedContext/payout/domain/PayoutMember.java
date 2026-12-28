package com.back.boundedContext.payout.domain;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.member.entity.ReplicaMember;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import static lombok.AccessLevel.PROTECTED;

@Entity
@NoArgsConstructor(access = PROTECTED)
@Table(name = "PAYOUT_MEMBER")
public class PayoutMember extends ReplicaMember {

    public PayoutMember(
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

    public static PayoutMember of(MemberDto memberDto) {
        return new PayoutMember(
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
