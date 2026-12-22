package com.back.shared.member;

import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.PostCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class MemberEventListener {

    //스포츠(글 작성)
    @EventListener
    public void handle(PostCreatedEvent postCreatedEvent) {
        PostDto postDto = postCreatedEvent.getPostDto();
        System.out.println("hi");
        System.out.println(postDto.getAuthorId());
    }
}
