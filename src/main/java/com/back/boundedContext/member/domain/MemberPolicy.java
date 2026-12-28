package com.back.boundedContext.member.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class MemberPolicy {

    private static int PASSWORD_CHANGE_DAYS;
    public static int POST_CREATION_REWARD;
    public static int POST_COMMENT_CREATION_REWARD;


    @Value("${member.policy.password-change-days}")
    public void setPasswordChangeDays(int days) {
        PASSWORD_CHANGE_DAYS = days;
    }

    @Value("${member.policy.post-creation-reward}")
    public void setPostCreationReward(int score) {
        POST_CREATION_REWARD = score;
    }

    @Value("${member.policy.post-comment-creation-reward}")
    public void setPostCommentCreationReward(int score) {
        POST_COMMENT_CREATION_REWARD = score;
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
