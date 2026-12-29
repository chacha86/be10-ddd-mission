package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.dto.OrderItemDto;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "MARKET_ORDER_ITEM")
@NoArgsConstructor(access = PROTECTED)
public class OrderItem extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private Order order;

    @ManyToOne(fetch = LAZY)
    private Product product;

    private String productName;

    private Long price;
    private Long salePrice;

    private final int payoutRate = MarketPolicy.PRODUCT_PAYOUT_RATE;

    public OrderItem(Order order, Product product) {
        this.order = order;
        this.product = product;
        this.productName = product.getName();
        this.price = product.getPrice();
        this.salePrice = product.getSalePrice();
    }

    public OrderItemDto toDto() {
        return new OrderItemDto(
                this.getId(),
                this.getCreateDate(),
                this.getModifyDate(),
                this.order.getId(),
                this.order.getBuyerId(),
                this.order.getBuyer().getNickname(),
                this.product.getSeller().getId(),
                this.product.getSeller().getNickname(),
                this.product.getId(),
                this.productName,
                this.price,
                this.salePrice,
                this.payoutRate,
                MarketPolicy.calculatePayoutFee(salePrice),
                MarketPolicy.calculateSalePriceWithoutFee(salePrice)
        );
    }
}
