package com.back.shared.member.event;

import com.back.shared.member.dto.MemberDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 신규 사용자가 등록되었음을 알리는 이벤트입니다.
 * 도메인 간 결합도를 낮추기 위해 {@code Member} 엔티티의 정보를 DTO에 담아 전달합니다.
 */
@Getter
@AllArgsConstructor
public class MemberJoinedEvent {
    private final MemberDto memberDto;
}
