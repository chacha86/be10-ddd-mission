package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.support.MemberSupport;
import com.back.boundedContext.member.app.usecase.MemberGetRandomSecureTipUseCase;
import com.back.boundedContext.member.app.usecase.MemberJoinUseCase;
import com.back.boundedContext.member.app.usecase.MemberRewardPostCommentCreationUseCase;
import com.back.boundedContext.member.app.usecase.MemberRewardPostCreationUseCase;
import com.back.boundedContext.member.domain.Member;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberFacade {

    private final MemberJoinUseCase memberJoinUseCase;
    private final MemberSupport memberSupport;
    private final MemberGetRandomSecureTipUseCase memberGetRandomSecureTipUseCase;
    private final MemberRewardPostCreationUseCase memberRewardPostCreationUseCase;
    private final MemberRewardPostCommentCreationUseCase memberRewardPostCommentCreationUseCase;

    public RsData<Member> join(String username, String password, String nickname) {
        return memberJoinUseCase.join(username, password, nickname);
    }

    @Transactional(readOnly = true)
    public long count() {
        return memberSupport.count();
    }

    @Transactional(readOnly = true)
    public Optional<Member> findById(int id) {
        return memberSupport.findById(id);
    }

    public Optional<Member> findByUsername(String username) {
        return memberSupport.findByUsername(username);
    }

    public RsData<String> getRandomSecureTip() {
        return memberGetRandomSecureTipUseCase.getRandomSecureTip();
    }

    @Transactional
    public void rewardPostCreation(int memberId) {
        memberRewardPostCreationUseCase.rewardPostCreation(memberId);
    }

    @Transactional
    public void rewardPostCommentCreation(int memberId) {
        memberRewardPostCommentCreationUseCase.rewardPostCommentCreation(memberId);
    }
}
