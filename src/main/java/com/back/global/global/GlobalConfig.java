package com.back.global.global;

import com.back.global.eventPublisher.EventPublisher;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
//spring은 @service, @Component, @Configuration 같은 걸 만들어
// 빈 등록해서 스프링이 직접 주입해줌
// @Entity는 스프링이 아니라 JPA가 보는 표기라 안 만들어줌
public class GlobalConfig {
    @Getter
    private static EventPublisher eventPublisher;

    @Autowired
    public void setEventPublisher(EventPublisher eventPublisher) {
        GlobalConfig.eventPublisher = eventPublisher;
    }
}