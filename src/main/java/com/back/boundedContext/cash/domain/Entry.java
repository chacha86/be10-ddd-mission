package com.back.boundedContext.cash.domain;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record Entry(
        EventType eventType,
        BigDecimal amount,
        String relTypeCode,
        int relId
) {
    public Entry {
        if (eventType == null) {
            throw new IllegalArgumentException("eventType은 필수입니다.");
        }
        if (relTypeCode == null || relTypeCode.isBlank()) {
            throw new IllegalArgumentException("relTypeCode는 필수입니다.");
        }
    }
}
