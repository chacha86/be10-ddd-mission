package com.back.boundedContext.member.app.usecase;

import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberGetRandomSecureTipUseCase {

    private final MemberPolicy memberPolicy;

    public RsData<String> getRandomSecureTip() {
        return new RsData<>("201-1", "TIP", "유저 비밀번호는 "+ memberPolicy.getNeedToChangePasswordDays() +"일마다 변경되어야합니다.");
    }
}
