package com.back.shared.member.out;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class MemberApiClient {
    // 밖으로 나가는 요청을 보냄 (RestClient)

    private final RestClient restClient;

    public MemberApiClient(@Value("${custom.global.internalBackUrl}") String internalBackUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(internalBackUrl + "/api/v1/member")
                //멤버 모듈 전체
                .build();
    }

    public  String getRandomSecureTip() {

        return restClient.get()
                .uri("/members/randomSecureTip")
                // 멤버들의 리소스
                .retrieve()
                .body(String.class);
    }
}
