package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.app.support.PayoutSupport;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutEventType;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.repository.PayoutCandidateItemRepository;
import com.back.global.exception.DomainException;
import com.back.shared.ModelTypeCodes;
import com.back.shared.market.dto.OrderItemDto;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class PayoutAddPayoutCandidateItemsUseCase {

    private final MarketApiClient marketApiClient;
    private final PayoutSupport payoutSupport;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    @Transactional
    public void addPayoutCandidateItems(int orderId, LocalDateTime paymentDate) {
        PayoutMember system = payoutSupport.findSystemMember();
        List<PayoutCandidateItem> candidates = marketApiClient
                .getOrderItemByOrderId(orderId)
                .stream()
                .flatMap(orderItem -> createCandidates(orderItem, paymentDate, system))
                .toList();

        payoutCandidateItemRepository.saveAll(candidates);
    }

    private Stream<PayoutCandidateItem> createCandidates(
            OrderItemDto orderItem,
            LocalDateTime paymentDate,
            PayoutMember system
    ) {

        PayoutMember seller = findMemberById(orderItem.sellerId());
        PayoutMember buyer = findMemberById(orderItem.buyerId());

        PayoutCandidateItem salesAmountCandidate = PayoutCandidateItem.builder()
                .eventType(PayoutEventType.PAYOUT_PRODUCT_SALES_AMOUNTS)
                .relTypeCode(ModelTypeCodes.ORDER_ITEM)
                .relId(orderItem.id())
                .paymentDate(paymentDate)
                .payer(buyer)
                .payee(seller)
                .amount(orderItem.salePriceWithoutFee())
                .build();

        PayoutCandidateItem feeCandidate = PayoutCandidateItem.builder()
                .eventType(PayoutEventType.PAYOUT_PRODUCT_SALES_FEE)
                .relTypeCode(ModelTypeCodes.ORDER_ITEM)
                .relId(orderItem.id())
                .paymentDate(paymentDate)
                .payer(buyer)
                .payee(system)
                .amount(orderItem.payoutFee())
                .build();

        return Stream.of(salesAmountCandidate, feeCandidate);
    }

    private PayoutMember findMemberById(int memberId) {
        return payoutSupport
                .findPayoutMemberRef(memberId)
                .orElseThrow(() -> new DomainException(
                        "404-1", "정산 회원을 찾을 수 없습니다. payoutMemberId = " + memberId));
    }
}
