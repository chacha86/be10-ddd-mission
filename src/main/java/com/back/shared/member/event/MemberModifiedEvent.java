package com.back.shared.member.event;

import com.back.shared.member.dto.MemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 사용자 정보가 수정되었음을 알리는 이벤트
 */
@Getter
@AllArgsConstructor
public class MemberModifiedEvent {
    private final MemberDto memberDto;
}
