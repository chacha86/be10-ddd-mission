package com.back.boundedContext.market.domain.entity;

import com.back.boundedContext.market.domain.MarketPolicy;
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
    private Order order;

    @ManyToOne(fetch = LAZY)
    private Product product;

    private String productName;
    private long price;
    private long salePrice;
    private double payoutRate;

    public OrderItem(Order order, Product product,
                     String productName, long price,
                     long salePrice, double payoutRate) {
        this.order = order;
        this.product = product;
        this.productName = productName;
        this.price = price;
        this.salePrice = salePrice;
        this.payoutRate = payoutRate;
    }

    public long getPayoutFee() {
        return MarketPolicy.calculatePayoutFee(
                getSalePrice(), getPayoutRate()
        );
    }

    public long getSalePriceWithoutFee() {
        return MarketPolicy.calculateSalePriceWithoutFee(
                getSalePrice(), getPayoutRate()
        );
    }
}
