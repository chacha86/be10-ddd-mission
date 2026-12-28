package com.back.shared.cash.out;

import com.back.global.rsData.RsData;
import com.back.shared.cash.dto.WalletDto;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Slf4j
@Component
@RequiredArgsConstructor
public class CashApiClient {

    private final RestClient cashRestClient;

    public WalletDto getWalletById(int walletId) {
        RsData<WalletDto> rsData = cashRestClient.get()
                .uri("/wallets/by-holder/" + walletId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        log.info(String.valueOf(rsData.getData()));

        return rsData.getData();
    }
}
