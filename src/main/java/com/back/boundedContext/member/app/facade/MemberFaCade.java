package com.back.boundedContext.member.app.facade;

import com.back.boundedContext.member.app.usecase.MemberJoinUseCase;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MemberFaCade {
    private final MemberRepository memberRepository;

    private final MemberJoinUseCase memberJoinUseCase;

    @Transactional
    public RsData<Member> join(String username, String password, String nickname){
        return memberJoinUseCase.join(username, password, nickname);
    }

    @Transactional(readOnly = true)
    public Optional<Member> findByUsername(String username) {
        return memberRepository.findByUsername(username);
    }

    @Transactional(readOnly = true)
    public Optional<Member> findById(int id){
        return memberRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public long count() {
        return memberRepository.count();
    }

    public String getRandomSecureTip(){
        return "비밀번호의 유효기간은 %d일 입니다.".formatted(MemberPolicy.PASSWORD_CHANGE_DAYS);
    }
}
