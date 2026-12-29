package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.dto.OrderDto;
import com.back.shared.market.event.MarketOrderPaymentCompletedEvent;
import com.back.shared.market.event.MarketOrderPaymentRequestedEvent;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MARKET_ORDER")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Order extends BaseIdAndTime {

    // orphanRemoval란 부모 엔티티와 연관이 끊어진(고아가 된) 자식 엔티티를 자동으로 삭제해주는 옵션입니다.
    @OneToMany(mappedBy = "order", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    private MarketMember buyer;

    // 주문 생성 당시 this.items 정가 합계
    private long price;

    // 주문 생성 당시 this.items 구매가 합계
    private long salePrice;

    // 결제요청일시 (결제 실패 시 null로 변경)
    private LocalDateTime requestPaymentDate;

    // 결제완료일시 (결제 성공 케이스만 값 존재)
    private LocalDateTime paymentDate;

    private LocalDateTime cancelDate;

    public Order(Cart cart) {
        this.buyer = cart.getBuyer();
        cart.getItems().forEach(item -> {
            addItem(item.getProduct());
        });
    }

    public OrderDto toDto() {
        return new OrderDto(
                getId(),
                getCreateDate(),
                getModifyDate(),
                buyer.getId(),
                buyer.getNickname(),
                price,
                salePrice,
                requestPaymentDate,
                paymentDate
        );
    }

    public void addItem(Product product) {
        OrderItem orderItem = new OrderItem(
                this,
                product,
                product.getName(),
                product.getPrice(),
                product.getSalePrice()
        );

        items.add(orderItem);

        price += product.getPrice();
        salePrice += product.getSalePrice();
    }

    /**
     * 결제가 성공하여 이 Order 객체가 지불 완료된 상태인지 조회
     * @return 지불되었으면 true, 아니면 false
     */
    public boolean isPaid() {
        return paymentDate != null;
    }

    /**
     * 주문의 결제 요청 시각을 기록하고 결제 요청이 들어왔음을 알리는 이벤트를 발행
     * @param pgPaymentAmount 외부 PG를 통한 추가 충전 금액
     */
    public void requestPayment(long pgPaymentAmount) {
        requestPaymentDate = LocalDateTime.now();

        publishEvent(
                new MarketOrderPaymentRequestedEvent(
                        toDto(),
                        pgPaymentAmount
                )
        );
    }

    /**
     * 결제 완료 시각을 기록하고 결제 완료 이벤트를 발행한다.
     */
    public void completePayment() {
        paymentDate = LocalDateTime.now();
        publishEvent(new MarketOrderPaymentCompletedEvent(toDto()));
    }

    /**
     * 결제 실패 시 호출) 결제일자 값을 null로 변경
     */
    public void cancelRequestPayment() {
        requestPaymentDate = null;
    }

    public boolean isCanceled() {
        return cancelDate != null;
    }

    public boolean isPaymentInProgress() {
        return requestPaymentDate != null && paymentDate == null && cancelDate == null;
    }


}
