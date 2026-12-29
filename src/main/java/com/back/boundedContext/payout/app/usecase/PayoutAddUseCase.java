package com.back.boundedContext.payout.app.usecase;

import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.dto.OrderItemDto;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutAddUseCase {

    private final MarketApiClient marketApiClient;

    public void add(MarketOrderDto dto){
        List<OrderItemDto> itemsDto = marketApiClient.getOrderItemList(dto.getId());
        System.out.println("===");
        for(OrderItemDto item : itemsDto){
            System.out.println(item.getId() + ": order :" + item.getProductName());
        }

    }
}
