package com.back.shared.member.event;

import com.back.shared.member.dto.MemberInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class MemberModifiedEvent {

    private final MemberInfo memberInfo;
}
