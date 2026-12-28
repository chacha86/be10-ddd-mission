package com.back.shared.cash.out;

import com.back.shared.cash.dto.WalletInfo;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CashApiClient {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8080/api/v1/cash")
            .build();

    public WalletInfo getWalletByHolderId(int holderId) {
        return restClient.get()
                .uri("/wallets/by-holder/{holderId}", holderId)
                .retrieve()
                .body(WalletInfo.class);
    }

    public long getBalanceByHolderId(int holderId) {
        return getWalletByHolderId(holderId).balance();
    }
}
