package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MARKET_CART")
@NoArgsConstructor
@Getter
public class Cart extends BaseIdAndTime {
    @OneToOne
    private MarketMember marketMember;
    @ManyToMany
    private List<Product> cartItems = new ArrayList<>();




    public Cart(MarketMember marketMember){
        this.marketMember = marketMember;
    }


    public void addItem(Product product){
        cartItems.add(product);
    }

    public boolean hasItems(){
        return !cartItems.isEmpty();
    }

}
