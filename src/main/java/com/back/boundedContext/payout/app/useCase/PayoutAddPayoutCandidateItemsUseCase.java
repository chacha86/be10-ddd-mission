package com.back.boundedContext.payout.app.useCase;

import com.back.boundedContext.payout.app.PayoutQueryService;
import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.entity.PayoutEventType;
import com.back.boundedContext.payout.domain.entity.PayoutMember;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.shared.market.dto.OrderInfo;
import com.back.shared.market.dto.OrderItemInfo;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PayoutAddPayoutCandidateItemsUseCase {

    private final MarketApiClient marketApiClient;
    private final PayoutQueryService payoutQueryService;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    public void addPayoutCandidateItems(OrderInfo orderInfo) {

        marketApiClient.getOrderItems(orderInfo.id())
                .forEach(item -> makePayoutCandidateItems(orderInfo, item));

        List<OrderItemInfo> items =
                marketApiClient.getOrderItems(orderInfo.id());

        items.forEach(item ->
                log.debug("orderItem.id : {}", item.id()));
    }

    private void makePayoutCandidateItems(OrderInfo orderInfo, OrderItemInfo item) {

        PayoutMember system = payoutQueryService.getSystemMember();
        PayoutMember buyer = payoutQueryService.getMemberById(item.buyerId());
        PayoutMember seller = payoutQueryService.getMemberById(item.sellerId());

        makePayoutCandidateItem(
                PayoutEventType.PRODUCT_SALE_COMMISSION,
                "OrderItem",
                item.id(),
                orderInfo.paymentDate(),
                buyer,
                system,
                item.payoutFee()
        );

        makePayoutCandidateItem(
                PayoutEventType.PRODUCT_SALE_PROCEEDS,
                "OrderItem",
                item.id(),
                orderInfo.paymentDate(),
                buyer,
                seller,
                item.salePriceWithoutFee()
        );
    }

    private void makePayoutCandidateItem(
            PayoutEventType eventType,
            String relTypeCode,
            int relId,
            LocalDateTime paymentDate,
            PayoutMember payer,
            PayoutMember payee,
            long amount
    ) {
        PayoutCandidateItem candidate = new PayoutCandidateItem(
                eventType,
                relTypeCode,
                relId,
                paymentDate,
                payer,
                payee,
                amount
        );

        payoutCandidateItemRepository.save(candidate);
    }
}