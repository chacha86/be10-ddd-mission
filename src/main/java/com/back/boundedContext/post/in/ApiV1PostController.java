package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.shared.post.dto.post.PostInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post/posts")
public class ApiV1PostController {

    private final PostFacade postFacade;

    @GetMapping
    public List<PostInfo> getItems() {

        return postFacade.getItems();
    }

    @GetMapping("/{id}")
    public PostInfo getItem(@PathVariable int id) {
        return postFacade.getItem(id);
    }

}
