package com.back.boundedContext.member.domain;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class MemberPolicy {
    public static int PASSWORD_CHANGE_DAYS = 90;

    public int getNeedToChangePasswordDays(){
        return PASSWORD_CHANGE_DAYS;
    }

    public boolean isNeedToChangePassword(LocalDateTime lastChangeDate){
        if(lastChangeDate == null) return true;

        return lastChangeDate.plusDays(PASSWORD_CHANGE_DAYS)
                .isBefore(LocalDateTime.now());
    }

    public Duration getNeedToChagePasswordPeriod(){
        return Duration.ofDays(PASSWORD_CHANGE_DAYS);
    }


}
