package com.back.boundedContext.post.in;

import com.back.shared.member.event.MemberJoinedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PostKafkaEventListener {

    @KafkaListener(
            topics = "MemberJoinedEvent",
            groupId = "PostEventListener__handle__1"
    )
    public void handle(MemberJoinedEvent event) {
        System.out.println("handle: " + event.member().id());
    }

    @KafkaListener(
            topics = "MemberJoinedEvent",
            groupId = "PostEventListener__handle__2"
    )
    public void handle2(MemberJoinedEvent event) {
        System.out.println("handle2: " + event.member().id());
    }

    @KafkaListener(
            topics = "MemberJoinedEvent",
            groupId = "PostEventListener__handle__2"
    )
    public void handle2Again(MemberJoinedEvent event) {
        System.out.println("handle2Again: " + event.member().id());
    }
}
