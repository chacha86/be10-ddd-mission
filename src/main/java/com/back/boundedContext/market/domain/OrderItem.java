package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "MARKET_ORDER_ITEM")
@NoArgsConstructor
@Getter
public class OrderItem extends BaseIdAndTime {

    @ManyToOne(fetch = LAZY)
    private Product product;
    @ManyToOne(fetch = LAZY)
    private Order order;
    private String productName;
    private long price;
    private long salePrice;
    private double payoutRate = MarketPolicy.PRODUCT_PAYOUT_RATE;

    //Sometimes allargsconstructor sometimes noargs cus this one has to lets the caller pass Product???
    public OrderItem(Order order, Product product, String productName, long price, long salePrice) {
        this.order = order;
        this.product = product;
        this.productName = product.getName();
        this.price = product.getPrice();
        this.salePrice = product.getSalePrice();
        this.payoutRate = payoutRate;
    }
}
