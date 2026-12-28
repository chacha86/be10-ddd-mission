package com.back.boundedContext.member.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class MemberPolicy {

    private static int PASSWORD_CHANGE_DAYS;

    @Value("${member.policy.password-change-days}")
    public void setPasswordChangeDays(int days) {
        PASSWORD_CHANGE_DAYS = days;
    }

    public int getNeedToChangePasswordDays() {
        return PASSWORD_CHANGE_DAYS;
    }

    protected boolean isNeedToChangePassword(LocalDateTime lastChangeDate) {
        return LocalDateTime.now().minusDays(90).isAfter(lastChangeDate);
    }

    protected Duration getNeedToChangePasswordPeriod() {
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }
}
