package com.back.shared.post.out;

import com.back.shared.post.dto.PostDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class PostApiClient {

    private final RestClient restClient;

    public PostApiClient(@Value("${custom.global.internalBackUrl}") String internalBackUrl){
        this.restClient =  RestClient.builder()
                .baseUrl(internalBackUrl + "/api/v1/post")
                .build();
    }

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
