package com.back.boundedContext.member.app.usecase;

import com.back.boundedContext.member.domain.MemberPolicy;
import org.springframework.stereotype.Service;

@Service
public class MemberGetRandomSecureTipUseCase {
    public String getRandomSecureTip(){
        return "비밀번호의 유효기간은 %d일 입니다.".formatted(MemberPolicy.PASSWORD_CHANGE_DAYS);
    }
}
