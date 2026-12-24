package com.back.shared.post.out;

import com.back.shared.post.dto.post.PostInfo;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class PostApiClient {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8080/api/v1/post")
            .build();

    public List<PostInfo> getItems() {
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<PostInfo>>() {});
    }

    public PostInfo getItem(int id) {
        return restClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(PostInfo.class);
    }
}
