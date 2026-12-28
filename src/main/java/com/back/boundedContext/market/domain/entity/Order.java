package com.back.boundedContext.market.domain.entity;

import com.back.global.exception.DomainException;
import com.back.global.jpa.entity.BaseIdAndTime;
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


    @OneToMany(
            mappedBy = "order",
            cascade = {PERSIST, REMOVE},
            orphanRemoval = true
    )
    private List<OrderItem> items = new ArrayList<>();

    public Order(Cart cart, double payoutRate) {
        this.buyer = cart.getBuyer();

        cart.getItems().forEach(item -> {
            addItem(item.getProduct(), payoutRate);
        });
    }

    private void addItem(Product product, double payoutRate) {
        OrderItem orderItem = new OrderItem(
                this,
                product,
                product.getName(),
                product.getPrice(),
                product.getSalePrice(),
                payoutRate
        );

        items.add(orderItem);

        price += product.getPrice();
        salePrice += product.getSalePrice();
    }

    public void requestPayment() {
        requestPaymentDate = LocalDateTime.now();
    }

    public void completePayment() {
        paymentDate = LocalDateTime.now();
    }

    public boolean isPaid() {
        return paymentDate != null;
    }

    public void cancelRequestPayment() {
        requestPaymentDate = null;
    }

    public boolean isCanceled() {
        return cancelDate != null;
    }

    public boolean isPaymentInProgress() {
        return requestPaymentDate != null
                && !isPaid()
                && !isCanceled();
    }

    public void validatePayable() {
        if (isCanceled()) {
            throw new DomainException("400-1", "이미 취소된 주문입니다.");
        }

        if (isPaymentInProgress()) {
            throw new DomainException("400-2", "이미 결제 진행 중인 주문입니다.");
        }

        if (isPaid()) {
            throw new DomainException("400-3", "이미 결제된 주문입니다.");
        }
    }
}
