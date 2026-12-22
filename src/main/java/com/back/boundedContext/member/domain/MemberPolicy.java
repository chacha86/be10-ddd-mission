package com.back.boundedContext.member.domain;

import java.time.Duration;
import java.time.LocalDateTime;

public class MemberPolicy {
    private static final int PASSWORD_CHANGE_DAYS = 90;

    public int getNeedToChangePasswordDays(){
        return PASSWORD_CHANGE_DAYS;
    }

    boolean isNeedToChangePassword(LocalDateTime lastChangeDate){
        return lastChangeDate.plusDays(getNeedToChangePasswordDays()).isBefore(LocalDateTime.now());
    }

    public Duration getNeedToChangePasswordPeriod(){
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }

}