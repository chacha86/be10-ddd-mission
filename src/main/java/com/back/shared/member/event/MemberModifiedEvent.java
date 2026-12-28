package com.back.shared.member.event;

import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

@Getter
public class MemberModifiedEvent {

    private final MemberDto memberDto;

    public MemberModifiedEvent(MemberDto memberDto) {
        this.memberDto = memberDto;
    }
}
