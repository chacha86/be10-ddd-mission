package com.back.boundedContext.post.in.controller;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/v1/post")
@RestController
@RequiredArgsConstructor
public class PostController {

    private final PostFacade postFacade;


    @GetMapping("/posts")
    public RsData<List<PostDto>> findPostsAll() {
        return postFacade.findPostsAll();
    }

    @GetMapping("/posts/{postId}")
    public RsData<PostDto> findPostById(
            @PathVariable int postId
    ) {
        return postFacade.findPostAndAuthorById(postId);
    }
}
