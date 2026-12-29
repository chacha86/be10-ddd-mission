package com.back.shared.market.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class OrderItemDto {

    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;

    private final int orderId;
    private final int productId;
    private final int buyerId;
    private final int sellerId;
    private final String productName;
    private final long salePrice;
    private final long payoutFee;
    private final long salePriceWithoutFee;
    private final double payoutRate;
}
