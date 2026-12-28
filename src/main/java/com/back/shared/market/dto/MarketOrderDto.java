package com.back.shared.market.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class MarketOrderDto {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;

    private final int buyerId;
    private final long salePrice;

    private final long payment;

    private final LocalDateTime requestPaymentDate;
    private final LocalDateTime PaymentDate;

    private final String modelTypeCode;

}
