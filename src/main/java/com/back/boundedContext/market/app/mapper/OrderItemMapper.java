package com.back.boundedContext.market.app.mapper;

import com.back.boundedContext.market.domain.entity.OrderItem;
import com.back.shared.market.dto.OrderItemInfo;

public final class OrderItemMapper {

    private OrderItemMapper() {
    }

    public static OrderItemInfo toInfo(OrderItem item) {
        return new OrderItemInfo(
                item.getId(),
                item.getCreateDate(),
                item.getModifyDate(),
                item.getOrder().getId(),
                item.getOrder().getBuyer().getId(),
                item.getOrder().getBuyer().getNickname(),
                item.getProduct().getSeller().getId(),
                item.getProduct().getSeller().getNickname(),
                item.getProduct().getId(),
                item.getProductName(),
                item.getPrice(),
                item.getSalePrice(),
                item.getPayoutRate(),
                item.getPayoutFee(),
                item.getSalePriceWithoutFee()
        );
    }
}
