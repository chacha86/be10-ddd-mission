package com.back.shared.member.event;

import com.back.boundedContext.member.domain.Member;
import com.back.shared.member.dto.MemberDto;
import lombok.Getter;

@Getter
public class MemberModifiedEvent {

    private final MemberDto memberDto;

    public MemberModifiedEvent(Member member) {
        this.memberDto = MemberDto.of(member);
    }
}
