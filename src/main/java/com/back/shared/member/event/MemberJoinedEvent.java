package com.back.shared.member.event;

import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

@Getter
public class MemberJoinedEvent {

    private final MemberDto memberDto;

    public MemberJoinedEvent(MemberDto memberDto) {
        this.memberDto = memberDto;
    }
}
