package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.useCase.MemberJoinUseCase;
import com.back.boundedContext.member.app.useCase.MemberUpdateActivityScoreUseCase;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberFacade  {

    private final MemberRepository memberRepository;
    private final MemberJoinUseCase memberJoinUseCase;
    private final MemberUpdateActivityScoreUseCase memberUpdateActivityScoreUseCase;
    private final MemberPolicy memberPolicy;

    @Transactional
    public RsData<Member> increaseActivityScore(int memberId, int amount) {
        return memberUpdateActivityScoreUseCase.increaseActivityScore(memberId, amount);
    }

    @Transactional
    public RsData<Member> join(String userName, String password, String nickname) {
        return memberJoinUseCase.join(userName, password, nickname);
    }

    public String getRandomSecureTip() {
        return "비밀번호의 유효기간은 %d일 입니다."
                .formatted(memberPolicy.getNeedToChangePasswordDays());
    }

    public long count() {
        return memberRepository.count();
    }

    public Optional<Member> findByUsername(String username) {
        return memberRepository.findByUsername(username);
    }

    public Optional<Member> findById(int authorId) {
        return memberRepository.findById(authorId);
    }
}