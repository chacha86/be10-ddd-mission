package com.back.shared.cash.event;

import com.back.shared.cash.dto.CashMemberDto;
import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

@Getter
public class CashMemberCreatedEvent {
    private final CashMemberDto cashMemberDto;

    public CashMemberCreatedEvent(MemberDto memberDto) {
        this.cashMemberDto = CashMemberDto.of(memberDto);
    }
}
