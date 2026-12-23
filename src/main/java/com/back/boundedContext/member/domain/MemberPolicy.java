package com.back.boundedContext.member.domain;

import java.time.Duration;
import java.time.LocalDateTime;

public class MemberPolicy {

    public final int PASSWORD_CHANGE_DAYS = 90;

    public int getNeedToChangePasswordDays() {
        return PASSWORD_CHANGE_DAYS;
    }

    public Duration getNeedToChangePasswordPeriod() {
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }

    public boolean isNeedToChangePassword(LocalDateTime lastChangeDate) {
        if (lastChangeDate == null) return true;

        return LocalDateTime.now().isAfter(
                lastChangeDate.plus(getNeedToChangePasswordPeriod())
        );
    }
}
