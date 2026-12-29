package com.back.boundedContext.payout.app;

import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutEventType;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.shared.market.dto.OrderDto;
import com.back.shared.market.dto.OrderItemDto;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 결제가 완료된 주문의 상품마다 플랫폼 수수료와 판매 대금에 대한 정산 후보를 한 건씩 저장한다.
 *
 * <p>취소와 환불 가능성을 고려해 이 단계에서는 후보만 저장한다.
 * 이후 {@link PayoutCollectPayoutItemsMoreUseCase}가 대기 기간이 지난 후보를 수령인별 정산서에 반영한다.
 */
@Service
@RequiredArgsConstructor
public class PayoutAddPayoutCandidateItemsUseCase {
    private final MarketApiClient marketApiClient;
    private final PayoutSupport payoutSupport;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    public void addPayoutCandidateItems(OrderDto order) {
        // 한 주문에 여러 판매자의 상품이 포함될 수 있어 주문 상품별로 판매자와 정산 금액을 조회한다.
        marketApiClient.getOrderItems(order.getId())
                .forEach(orderItem -> makePayoutCandidateItems(order, orderItem));
    }

    /**
     * 두 후보에 같은 구매자와 주문 상품 ID를 기록해 원래 거래를 추적할 수 있게 한다.
     * 수수료와 판매 대금은 Market에서 주문 당시 정산 비율로 계산한 값을 그대로 사용한다.
     */
    private void makePayoutCandidateItems(OrderDto order, OrderItemDto orderItem) {
        PayoutMember system = payoutSupport.findSystemMember().get();
        PayoutMember buyer = payoutSupport.findMemberById(orderItem.getBuyerId()).get();
        PayoutMember seller = payoutSupport.findMemberById(orderItem.getSellerId()).get();

        // 플랫폼 수수료는 system 계정이 받는다.
        makePayoutCandidateItem(
                PayoutEventType.정산__상품판매_수수료,
                orderItem.getModelTypeCode(),
                orderItem.getId(),
                order.getPaymentDate(),
                buyer,
                system,
                orderItem.getPayoutFee()
        );

        // 판매자는 수수료를 제외한 판매 대금을 받는다.
        makePayoutCandidateItem(
                PayoutEventType.정산__상품판매_대금,
                orderItem.getModelTypeCode(),
                orderItem.getId(),
                order.getPaymentDate(),
                buyer,
                seller,
                orderItem.getSalePriceWithoutFee()
        );
    }

    /**
     * 정산 후보 한 건을 저장한다. 대기 기간의 기준은 주문의 결제 완료 시각이다.
     * 정산서에 항목을 추가할 때까지 후보의 payoutItem은 null로 남는다.
     */
    private void makePayoutCandidateItem(
            PayoutEventType eventType,
            String relTypeCode,
            int relId,
            LocalDateTime paymentDate,
            PayoutMember payer,
            PayoutMember payee,
            long amount
    ) {
        PayoutCandidateItem payoutCandidateItem = new PayoutCandidateItem(
                eventType,
                relTypeCode,
                relId,
                paymentDate,
                payer,
                payee,
                amount
        );

        payoutCandidateItemRepository.save(payoutCandidateItem);
    }
}
