package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.global.rsData.RsData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@Slf4j
public class MemberDataInit {
    private final MemberDataInit self;
    private final MemberFacade memberFacade;

    public MemberDataInit(
            @Lazy MemberDataInit self,
            MemberFacade memberFacade
    ) {
        this.self = self;
        this.memberFacade = memberFacade;
    }

    @Bean
    @Order(1)
    public ApplicationRunner memberDataInitApplicationRunner() {
        return args -> {
            self.makeBaseMembers();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberFacade.count() > 0) return;

        Member systemMember = joinMember("system", "1234", "시스템");
        Member holdingMember = joinMember("holding", "1234", "홀딩");
        Member adminMember = joinMember("admin", "1234", "관리자");
        Member user1Member = joinMember("user1", "1234", "유저1");
        Member user2Member = joinMember("user2", "1234", "유저2");
        Member user3Member = joinMember("user3", "1234", "유저3");
    }

    private Member joinMember(String username, String password, String nickname) {
        RsData<Member> rsData = memberFacade.join(username, password, nickname);
        log.info("[RsData] resultCode={}, msg={}, memberId={}",
                rsData.getResultCode(), rsData.getMsg(), rsData.getData().getId());
        return rsData.getData();
    }
}
