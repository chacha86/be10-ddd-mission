package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.PostFacade;
import com.back.boundedContext.post.domain.Post;
import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post/posts")
public class PostController {
    private final PostFacade postFacade;

    @GetMapping
    public List<PostDto> getPostList(){
        return postFacade.findAllDto();
    }

    @GetMapping("/{id}")
    public PostDto getPostByIdDto(@PathVariable int id){
        return postFacade.findByIdDto(id);
    }
}
