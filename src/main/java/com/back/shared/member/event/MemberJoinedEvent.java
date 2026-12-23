package com.back.shared.member.event;

import com.back.shared.member.dto.MemberInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class MemberJoinedEvent {
    private final MemberInfo memberInfo;
}
