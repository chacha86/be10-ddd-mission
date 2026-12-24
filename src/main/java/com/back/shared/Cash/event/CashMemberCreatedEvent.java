package com.back.shared.Cash.event;

import com.back.shared.Cash.dto.CashMemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@AllArgsConstructor
public class CashMemberCreatedEvent {
    private final CashMemberDto cashMember;
}
