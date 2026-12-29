package com.back.shared.market.out;

import com.back.global.rsData.RsData;
import com.back.shared.market.dto.OrderItemDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class MarketApiClient {

    private final RestClient marketRestClient;

    public List<OrderItemDto> getOrderItemByOrderId(int orderId) {
        RsData<List<OrderItemDto>> rsData = marketRestClient.get()
                .uri("/orders/"+ orderId +"/items")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        log.info(String.valueOf(rsData.getData()));

        return rsData.getData();
    }
}
