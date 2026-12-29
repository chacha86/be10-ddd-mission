package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@NoArgsConstructor(access = PROTECTED)
@Table(name = "MARKET_PRODUCT")
public class Product extends BaseIdAndTime {

    @Getter
    @ManyToOne(fetch = LAZY)
    private MarketMember seller;

    private String sourceTypeCode;
    private int sourceId;

    @Getter
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Getter
    private Long price;

    @Getter
    private Long salePrice;

    public Product(
            MarketMember seller,
            String sourceTypeCode,
            int sourceId,
            String name,
            String description,
            Long price,
            Long salePrice
    ) {
        this.seller = seller;
        this.sourceTypeCode = sourceTypeCode;
        this.sourceId = sourceId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.salePrice = salePrice;
    }
}
