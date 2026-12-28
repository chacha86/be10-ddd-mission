package com.back.boundedContext.market.out;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
public class TossPaymentsClient {

    private final RestClient restClient;

    public TossPaymentsClient(
            @Value("${custom.market.toss.payments.base-url}") String baseUrl,
            @Value("${custom.market.toss.payments.secret-key}") String secretKey
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeaders(httpHeaders ->
                        httpHeaders.setBasicAuth(secretKey, ""))
                .build();
    }

    public void confirmPayment(
            String paymentKey,
            String orderId,
            long amount
    ) {
        restClient.post()
                .uri("/v1/payments/confirm")
                .contentType(APPLICATION_JSON)
                .body(new ConfirmRequest(paymentKey, orderId, amount))
                .retrieve()
                .toBodilessEntity();
    }

    private record ConfirmRequest(
            String paymentKey,
            String orderId,
            long amount
    ) {
    }

}
