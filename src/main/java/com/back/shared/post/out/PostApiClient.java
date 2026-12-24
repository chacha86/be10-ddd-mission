package com.back.shared.post.out;

import com.back.shared.post.dto.PostDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class PostApiClient {
    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8080/api/v1/post")
            .build();

    public List<PostDto> getPostList() {
        PostDto[] dtos = restClient.get()
                .uri("/posts")
                .retrieve()
                .body(PostDto[].class);
        return List.of(dtos);
    }

    public PostDto getPost(int id) {
        return restClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(PostDto.class);
    }
}
