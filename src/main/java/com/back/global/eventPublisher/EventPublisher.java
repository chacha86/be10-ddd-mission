package com.back.global.eventPublisher;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

/**
 * 이벤트 발행을 관리합니다.
 */
@Service
@RequiredArgsConstructor
public class EventPublisher {
    private final ApplicationEventPublisher applicationEventPublisher;

    /**
     * 전달받은 이벤트 객체를 발행합니다.
     *
     * @param event 발행할 이벤트 객체
     */
    public void publish(Object event) {
        applicationEventPublisher.publishEvent(event);
    }
}