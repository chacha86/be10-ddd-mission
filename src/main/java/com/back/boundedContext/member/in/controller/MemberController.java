package com.back.boundedContext.member.in.controller;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberFacade memberFacade;


    @GetMapping("/members/randomSecureTip")
    public RsData<String> getRandomSecureTip() {
        return memberFacade.getRandomSecureTip();
    }
}
