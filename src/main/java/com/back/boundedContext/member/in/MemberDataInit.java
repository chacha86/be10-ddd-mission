package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.global.eventPublisher.KafkaEventPublisher;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.member.event.MemberJoinedEvent;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Configuration
public class MemberDataInit {

    private final MemberDataInit self;
    private final MemberFacade memberFacade;
    private final KafkaEventPublisher kafkaEventPublisher;

    public MemberDataInit(
            @Lazy MemberDataInit self,
            MemberFacade memberFacade,
            KafkaEventPublisher kafkaEventPublisher
    ) {
        this.self = self;
        this.memberFacade = memberFacade;
        this.kafkaEventPublisher = kafkaEventPublisher;
    }

    @Bean
    @Order(1)
    public ApplicationRunner memberDataInitRunner() {
        return args -> self.makeBaseMembers();
    }

    @Bean
    @Order(2)
    @Profile("dev")
    public ApplicationRunner kafkaEventInitRunner() {
        return args -> {
            MemberInfo memberInfo = new MemberInfo(
                    1,
                    LocalDateTime.now(),
                    LocalDateTime.now(),
                    "system",
                    "시스템",
                    0
            );

            MemberJoinedEvent event = new MemberJoinedEvent(memberInfo);

            kafkaEventPublisher.publish(event);
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberFacade.count() > 0) return;

        memberFacade.join("system", "1234", "시스템");
        memberFacade.join("holding", "1234", "홀딩");
        memberFacade.join("admin", "1234", "관리자");
        memberFacade.join("user1", "1234", "유저1");
        memberFacade.join("user2", "1234", "유저2");
        memberFacade.join("user3", "1234", "유저3");
    }
}