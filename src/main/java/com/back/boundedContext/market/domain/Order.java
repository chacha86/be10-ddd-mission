package com.back.boundedContext.market.domain;

import com.back.global.exception.DomainException;
import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.event.MarketOrderPaymentCompletedEvent;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "MARKET_ORDER")
@NoArgsConstructor
@Getter
public class Order extends BaseIdAndTime {
    @ManyToOne(fetch = LAZY)
    private MarketMember buyer;

    private long price;

    private long salePrice;

    private LocalDateTime requestPaymentDate;
    private LocalDateTime paymentDate;
    private LocalDateTime cancelDate;

    @OneToMany(mappedBy = "order", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public Order(Cart cart) {
        this.buyer = cart.getMarketMember();

        cart.getCartItems().forEach(this::addItem);
    }

    public boolean isPaid(){
        return paymentDate != null;
    }

    public void clearRequestPaymentDate(){
        this.requestPaymentDate = null;
    }

    public void completePayment(long payment){
        if(this.isPaid()) throw new DomainException("404-4", "이미 처리 완료된 주문입니다.");
        this.paymentDate = LocalDateTime.now();
        publishEvent(new MarketOrderPaymentCompletedEvent(this.toDto(payment)));
    }

    public boolean isCanceled(){
        return cancelDate != null;
    }

    public boolean isPaymentInProgress(){
        return this.paymentDate == null && this.requestPaymentDate != null;
    }

    public void requestPayment(){
        if(this.isPaymentInProgress()) throw new DomainException("404-3", "해당 주문은 처리중입니다.");
        if(this.isPaid()) throw new DomainException("404-4", "이미 처리 완료된 주문입니다.");
        this.requestPaymentDate = LocalDateTime.now();
    }



    // 주문 이후 상품 정보가 바뀌어도 주문 금액이 유지되도록 주문 당시의 값을 복사한다.
    public void addItem(Product product) {
        items.add(new OrderItem(
                this,
                product,
                product.getTitle(),
                product.getFixedPrice(),
                product.getSalePrice()
        ));

        price += product.getFixedPrice();
        salePrice += product.getSalePrice();
    }

    public MarketOrderDto toDto(long payment){
        return new MarketOrderDto(getId(), getCreateDate(), getModifyDate(), getBuyer().getId(), getSalePrice(), payment, getRequestPaymentDate(), getPaymentDate());
    }
}
