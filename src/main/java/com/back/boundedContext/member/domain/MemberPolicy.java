package com.back.boundedContext.member.domain;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class MemberPolicy {

    private static final int PASSWORD_CHANGE_DAYS = 90;

    protected int getNeedToChangePasswordDays() {
        return PASSWORD_CHANGE_DAYS;
    }

    protected boolean isNeedToChangePassword(LocalDateTime lastChangeDate) {
        return LocalDateTime.now().minusDays(90).isAfter(lastChangeDate);
    }

    public Duration getNeedToChangePasswordPeriod() {
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }
}
