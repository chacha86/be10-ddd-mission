package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.event.MarketOrderPaymentCompletedEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static jakarta.persistence.CascadeType.PERSIST;
import static jakarta.persistence.CascadeType.REMOVE;
import static jakarta.persistence.FetchType.LAZY;
import static lombok.AccessLevel.PROTECTED;

@Entity
@Table(name = "MARKET_ORDER")
@NoArgsConstructor(access = PROTECTED)
public class Order extends BaseIdAndTime {

    @Getter
    @ManyToOne(fetch = LAZY)
    private MarketMember buyer;

    @Getter
    @OneToMany(mappedBy = "order", cascade = {PERSIST, REMOVE}, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Long totalPrice = 0L;

    @Getter
    private Long totalSalePrice = 0L;

    private LocalDateTime requestPaymentDate;
    private LocalDateTime paymentDate;

    public Order(Cart cart) {
        if (!cart.hasItems())
            throw new IllegalStateException("장바구니가 비어 있습니다.");

        this.buyer = cart.getOwner();
        this.status = OrderStatus.NOT_STARTED;

        cart.getItems().forEach(cartItem -> {
            Product product = cartItem.getProduct();
            this.totalPrice += product.getPrice();
            this.totalSalePrice += product.getSalePrice();
            this.addItem(new OrderItem(this, product));
        });
    }

    public void requestPayment(BigDecimal pgPaymentAmount) {
        this.requestPaymentDate = LocalDateTime.now();
        this.status = OrderStatus.EXECUTING;
        publishEvent(
                new MarketOrderPaymentRequestedEvent(this.getId(), buyer.getId(), pgPaymentAmount, BigDecimal.valueOf(totalSalePrice))
        );
    }

    private void addItem(OrderItem orderItem) {
        this.items.add(orderItem);
    }

    public void completePayment() {
        this.paymentDate = LocalDateTime.now();
        this.status = OrderStatus.SUCCESS;
        publishEvent(new MarketOrderPaymentCompletedEvent(this.getId(), this.paymentDate));
    }

    public void failurePayment() {
        if (Objects.nonNull(paymentDate))
            throw new IllegalStateException("이미 결제과 완료된 주문입니다.");

        this.status = OrderStatus.FAILURE;
        this.requestPaymentDate = null;
    }

    public boolean isPaid() {
        return status.equals(OrderStatus.SUCCESS);
    }

    public boolean isCanceled() {
        return status.equals(OrderStatus.FAILURE);
    }

    public boolean isExecuting() {
        return this.status.equals(OrderStatus.EXECUTING);
    }

    public int getBuyerId() {
        return buyer.getId();
    }
}
