package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.facade.MemberFaCade;
import com.back.boundedContext.member.domain.Member;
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
    private final MemberFaCade memberFaCade;

    public MemberDataInit(
            @Lazy MemberDataInit self,
            MemberFaCade memberFaCade
    ) {
        this.self = self;
        this.memberFaCade = memberFaCade;
    }

    @Bean
    @Order(1)
    public ApplicationRunner memberInitDataRunner() {
        return args -> {
            self.makeBaseMembers();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberFaCade.count() > 0) return;

        Member systemMember = memberFaCade.join("system", "1234", "시스템").getData();
        Member holdingMember = memberFaCade.join("holding", "1234", "홀딩").getData();
        Member adminMember = memberFaCade.join("admin", "1234", "관리자").getData();
        Member user1Member = memberFaCade.join("user1", "1234", "유저1").getData();
        Member user2Member = memberFaCade.join("user2", "1234", "유저2").getData();
        Member user3Member = memberFaCade.join("user3", "1234", "유저3").getData();
    }

}