package com.back.boundedContext.member.app.useCase;

import com.back.boundedContext.member.domain.MemberPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberGetRandomSecureTipUseCase {
    private final MemberPolicy memberPolicy;

    public String getRandomSecureTip(){
        String secureTip = "비밀번호의 유효기간은 "+ memberPolicy.getNeedToChangePasswordDays() + "일 입니다.";
        return secureTip;
    }
}
