package com.back.shared.market.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class OrderItemDto {
  private final int id;
  private final LocalDateTime createDate;
  private final LocalDateTime modifyDate;
  private final int orderId;
  private final int buyerId;
  private final int sellerId;
  private final int productId;
  private final long price;
  private final long salePrice;
  private final String buyerName;
  private final String sellerName;
  private final String productName;
  private final double payoutRate;
}
