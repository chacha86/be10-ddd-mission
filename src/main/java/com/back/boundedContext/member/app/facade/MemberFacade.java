package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.service.MemberQueryService;
import com.back.boundedContext.member.app.useCase.MemberGetRandomSecureTipUseCase;
import com.back.boundedContext.member.app.useCase.MemberIncreaseActivityScoreUseCase;
import com.back.boundedContext.member.app.useCase.MemberJoinUseCase;
import com.back.boundedContext.member.domain.Member;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberFacade  {

    private final MemberJoinUseCase memberJoinUseCase;
    private final MemberQueryService memberQueryService;
    private final MemberGetRandomSecureTipUseCase memberGetRandomSecureTipUseCase;
    private final MemberIncreaseActivityScoreUseCase memberIncreaseActivityScoreUseCase;

    @Transactional
    public RsData<Member> join(String username, String password, String nickname) {
        return memberJoinUseCase.join(username, password, nickname);
    }

    @Transactional
    public void increaseActivityScore(int memberId, int score) {
        memberIncreaseActivityScoreUseCase.increaseActivityScore(memberId, score);
    }

    public String getRandomSecureTip() {
        return memberGetRandomSecureTipUseCase.getRandomSecureTip();
    }

    public long count() {
        return memberQueryService.count();
    }

    public Optional<Member> findById(int id) {
        return memberQueryService.findById(id);
    }
}