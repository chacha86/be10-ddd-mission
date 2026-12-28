package com.back.shared.market.dto;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Order;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class OrderDto {
    private int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private int customerId;
    private final String customerName;
    private LocalDateTime requestPaymentDate;
    private LocalDateTime paymentDate;
    private long price;
    private long salePrice;

    public OrderDto(Order order) {
        this(
                order.getId(),
                order.getCreateDate(),
                order.getModifyDate(),
                order.getBuyer().getId(),
                order.getBuyer().getNickname(),
                order.getRequestPaymentDate(),
                order.getPaymentDate(),
                order.getPrice(),
                order.getSalePrice()
        );
    }
}
