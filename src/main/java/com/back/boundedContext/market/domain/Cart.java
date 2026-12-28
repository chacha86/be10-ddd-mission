package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseManualIdAndTime;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@NoArgsConstructor(access = PROTECTED)
@Table(name = "MARKET_CART")
public class Cart extends BaseManualIdAndTime {

    @Getter
    @MapsId
    @OneToOne(fetch = LAZY)
    @JoinColumn(name = "id")
    private MarketMember owner;

    @OneToMany(mappedBy = "cart", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    private int itemCount = 0;

    public Cart(MarketMember owner) {
        this.owner = owner;
    }

    public List<CartItem> getItems() {
        return items.stream().toList();
    }

    public boolean hasItems() {
        return itemCount > 0;
    }

    public void addItem(Product product) {
        CartItem cartItem = new CartItem(this, product);
        items.add(cartItem);
        this.itemCount++;
    }

    public void clearItems() {
        this.items.clear();
        this.itemCount = 0;
    }
}
