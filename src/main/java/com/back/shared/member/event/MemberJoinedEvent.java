package com.back.shared.member.event;

import com.back.shared.member.dto.MemberInfo;
import com.back.standard.event.HasEventName;

public record MemberJoinedEvent(MemberInfo member)
        implements HasEventName {
}
