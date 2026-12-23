package com.back.shared.member.out;

import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
@RequiredArgsConstructor
public class MemberApiClient {

    private final RestClient memberRestClient;

    public String getRandomSecureTip() {
        RsData<String> rsData = memberRestClient.get()
                .uri("/members/randomSecureTip")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        log.info(rsData.getData());

        return rsData.getData();
    }
}
