package com.back.shared.market.dto;

import com.back.boundedContext.market.domain.entity.Order;
import com.back.standard.modelType.HasModelTypeCode;

import java.time.LocalDateTime;

public record OrderInfo(
        int id,
        LocalDateTime createDate,
        LocalDateTime modifyDate,
        int customerId,
        String customerName,
        long price,
        long salePrice,
        LocalDateTime requestPaymentDate,
        LocalDateTime paymentDate
) implements HasModelTypeCode {
    public OrderInfo(Order order) {
        this(
                order.getId(),
                order.getCreateDate(),
                order.getModifyDate(),
                order.getBuyer().getId(),
                order.getBuyer().getNickname(),
                order.getPrice(),
                order.getSalePrice(),
                order.getRequestPaymentDate(),
                order.getPaymentDate()
        );
    }

    @Override
    public String getModelTypeCode() {
        return "Order";
    }
}