package com.back.shared.cash.out;

import com.back.shared.cash.dto.WalletInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CashApiClient {

    private final RestClient restClient;

    public CashApiClient(
            @Value("${custom.global.internal-back-url}") String internalBackUrl
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(internalBackUrl + "/api/v1/cash")
                .build();
    }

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
