package com.back.shared.market.dto;

import com.back.standard.modelType.HasModelTypeCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class OrderItemDto implements HasModelTypeCode {
    private final int id;
    private final LocalDateTime createDate;
    private final LocalDateTime modifyDate;
    private final int orderId;
    private final int buyerId;
    private final String buyerName;
    private final int sellerId;
    private final String sellerName;
    private final int productId;
    private final String productName;
    private final long price;
    private final long salePrice;
    // 주문 당시 판매자 정산 비율 (%)
    private final double payoutRate;
    // 플랫폼이 받는 수수료 (금액)
    private final long payoutFee;
    // 수수료를 제외하고 판매자가 받는 정산 (금액)
    private final long salePriceWithoutFee;

    @Override
    public String getModelTypeCode() {
        return "OrderItem";
    }
}
