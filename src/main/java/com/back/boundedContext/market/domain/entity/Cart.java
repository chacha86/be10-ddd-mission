package com.back.boundedContext.market.domain.entity;

import com.back.shared.member.domain.BaseManualIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MARKET_CART")
@Getter
@NoArgsConstructor
public class Cart extends BaseManualIdAndTime {

    @OneToOne(fetch = FetchType.LAZY)
    private MarketMember buyer;

    @OneToMany(
            mappedBy = "cart",
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
            orphanRemoval = true
    )
    private List<CartItem> items = new ArrayList<>();

    private int itemsCount;

    public Cart(MarketMember buyer) {
        super(buyer.getId());
        this.buyer = buyer;
    }

    public boolean hasItems() {
        return itemsCount > 0;
    }

    public void addItem(Product product) {
        CartItem cartItem = new CartItem(this, product);
        items.add(cartItem);
        itemsCount++;
    }

    public void clearItems() {
        this.items.clear();
        this.itemsCount = 0;
    }
}