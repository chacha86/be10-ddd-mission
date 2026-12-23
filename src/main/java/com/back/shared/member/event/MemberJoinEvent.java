package com.back.shared.member.event;

import com.back.shared.member.domain.MemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemberJoinEvent {
    private final MemberDto member;
}
