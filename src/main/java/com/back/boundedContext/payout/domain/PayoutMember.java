package com.back.boundedContext.payout.domain;


import com.back.shared.member.domain.ReplicaMember;
import com.back.shared.payout.dto.PayoutMemberDto;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "PAYOUT_MEMBER")
@NoArgsConstructor
@Getter
public class PayoutMember extends ReplicaMember {
    public PayoutMember(int id, LocalDateTime createDate, LocalDateTime modifyDate, String username, String nickname, int activityScore){
        super(id, createDate, modifyDate, username, nickname, activityScore);
    }

    public PayoutMemberDto toDto(){
        return new PayoutMemberDto(getId(), getCreateDate(), getModifyDate(), getUsername(), getNickname(), getActivityScore());
    }
}
