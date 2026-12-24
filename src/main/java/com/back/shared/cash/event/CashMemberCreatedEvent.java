package com.back.shared.cash.event;

import com.back.shared.cash.dto.CashMemberInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CashMemberCreatedEvent {

    private final CashMemberInfo memberInfo;
}
