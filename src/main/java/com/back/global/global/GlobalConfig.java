package com.back.global.global;

import com.back.global.eventPublisher.EventPublisher;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GlobalConfig {
    @Getter
    private static EventPublisher eventPublisher;

    /**
     * Spring이 주입한 EventPublisher를 static 필드에 저장합니다.
     * Spring Bean으로 관리되지 않는 엔티티에서도 이벤트를 발행할 수 있도록 합니다.
     *
     * @param eventPublisher Spring이 관리하는 이벤트 퍼블리셔
     */
    @Autowired
    public void setEventPublisher(EventPublisher eventPublisher) {
        GlobalConfig.eventPublisher = eventPublisher;
    }
}