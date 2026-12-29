package com.back.shared.market.dto;

import com.back.standard.modelType.HasModelTypeCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class OrderDto implements HasModelTypeCode {
    private int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private int customerId;
    private final String customerName;
    private LocalDateTime requestPaymentDate;
    private LocalDateTime paymentDate;
    private long price;
    private long salePrice;

    @Override
    public String getModelTypeCode() {
        return "Order";
    }
}
