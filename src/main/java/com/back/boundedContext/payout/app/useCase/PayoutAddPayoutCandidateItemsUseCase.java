package com.back.boundedContext.payout.app.useCase;

import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.dto.OrderItemInfo;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PayoutAddPayoutCandidateItemsUseCase {

    private final MarketApiClient marketApiClient;

    public void addPayoutCandidateItems(OrderInfo orderInfo) {

        List<OrderItemInfo> items =
                marketApiClient.getOrderItems(orderInfo.id());

        items.forEach(item ->
                log.debug("orderItem.id : {}", item.id()));
    }
}