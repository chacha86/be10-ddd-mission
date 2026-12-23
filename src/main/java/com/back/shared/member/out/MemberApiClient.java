package com.back.shared.member.out;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class MemberApiClient {
    // 밖으로 나가는 요청을 보냄 (RestClient)

    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8080/api/v1/member")
            //멤버 모듈 전체
            .build();

    public  String getRandomSecureTip() {

        return restClient.get()
                .uri("/members/randomSecureTip")
                // 멤버들의 리소스
                .retrieve()
                .body(String.class);
    }
}
