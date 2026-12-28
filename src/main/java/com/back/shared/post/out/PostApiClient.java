package com.back.shared.post.out;

import com.back.shared.post.dto.post.PostInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Service
public class PostApiClient {

    private final RestClient restClient;

    public PostApiClient(
            @Value("${custom.global.internal-back-url}") String internalBackUrl
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(internalBackUrl + "/api/v1/post")
                .build();
    }

    public PostInfo getItem(int id) {
        return restClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(PostInfo.class);
    }

    public List<PostInfo> getItems() {
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<PostInfo>>() {});
    }
}
