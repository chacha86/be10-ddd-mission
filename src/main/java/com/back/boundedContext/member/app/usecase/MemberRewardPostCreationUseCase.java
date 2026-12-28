package com.back.boundedContext.member.app.usecase;

import com.back.boundedContext.member.app.support.MemberSupport;
import com.back.boundedContext.member.domain.MemberPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberRewardPostCreationUseCase {

    private final MemberSupport memberSupport;

    @Transactional
    public void rewardPostCreation(int memberId) {
        memberSupport
                .findById(memberId)
                .ifPresent(member -> member.increaseActivityScore(MemberPolicy.POST_CREATION_REWARD));
    }
}
