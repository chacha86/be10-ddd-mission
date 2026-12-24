package com.back.shared.member.event;


//글 작성 - postcreatedevent - >
// 점수 증가 - membermodifiedevent-postmember 갱신

import com.back.shared.member.dto.MemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MemberModifiedEvent {
    private final MemberDto member;
}
