package com.back.shared.market.dto;

import com.back.standard.modelType.HasModelTypeCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class MarketOrderDto implements HasModelTypeCode {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;

    private final int buyerId;
    private final long salePrice;

    private final long payment;

    private final LocalDateTime requestPaymentDate;
    private final LocalDateTime PaymentDate;

    public String getModelTypeCode(){
        return "Order";
    }



}
