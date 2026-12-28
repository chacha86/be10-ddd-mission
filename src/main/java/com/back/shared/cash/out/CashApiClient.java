package com.back.shared.cash.out;

import com.back.shared.cash.dto.WalletDto;
import com.back.shared.post.dto.PostDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class CashApiClient {
    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8080/api/v1/cash")
            .build();

    public WalletDto getWallet(int id) {
        return restClient.get()
                .uri("/wallets/by-holder/{id}", id)
                .retrieve()
                .body(WalletDto.class);

    }
}
