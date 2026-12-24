package com.back.shared.post.out;

import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class PostApiClient {

    private final RestClient postRestClient;

    public List<PostDto> getPostsAll() {
        RsData<List<PostDto>> rsData = postRestClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        log.info(String.valueOf(rsData.getData().size()));

        return rsData.getData();
    }

    public PostDto getPostById(int postId) {
        RsData<PostDto> rsData = postRestClient.get()
                .uri("/posts/post/" + postId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        log.info(String.valueOf(rsData.getData()));

        return rsData.getData();
    }
}
