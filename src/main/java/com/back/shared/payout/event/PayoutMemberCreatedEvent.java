package com.back.shared.payout.event;

import com.back.shared.member.dto.MemberDto;
import com.back.shared.payout.dto.PayoutMemberDto;
import lombok.Getter;

@Getter
public class PayoutMemberCreatedEvent {
    private final PayoutMemberDto payoutMemberDto;

    public PayoutMemberCreatedEvent(MemberDto memberDto) {
        this.payoutMemberDto = PayoutMemberDto.of(memberDto);
    }
}
