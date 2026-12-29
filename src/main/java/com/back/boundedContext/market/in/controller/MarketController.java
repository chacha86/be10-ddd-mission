package com.back.boundedContext.market.in.controller;

import com.back.boundedContext.market.app.support.MarketSupport;
import com.back.boundedContext.market.domain.Order;
import com.back.boundedContext.market.domain.OrderItem;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.market.dto.OrderItemDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/market")
public class MarketController {

    private final MarketSupport marketSupport;

    @GetMapping("/orders/{orderId}/items")
    public RsData<List<OrderItemDto>> getOrderItemsByOrderId(
            @PathVariable int orderId
    ) {
        Order order = marketSupport.findOrderItemsByOrderId(orderId)
                .orElseThrow(() -> new DomainException("401-1", "주문이 없습니다. orderId = " + orderId));

        List<OrderItemDto> dtos = order.getItems().stream()
                .map(OrderItem::toDto)
                .toList();

        return new RsData<>("200-1", "SUCCESS", dtos);
    }
}
