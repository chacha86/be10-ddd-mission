package com.back.boundedContext.payout.app.usecase;

import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.out.PayoutMemberRepository;
import com.back.boundedContext.payout.out.payoutCandidateItemRepository;
import com.back.global.exception.DomainException;
import com.back.shared.market.dto.MarketOrderDto;
import com.back.shared.market.dto.OrderItemDto;
import com.back.shared.market.out.MarketApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayoutAddUseCase {

    private final MarketApiClient marketApiClient;
    private final PayoutMemberRepository payoutMemberRepository;
    private final payoutCandidateItemRepository payoutCandidateItemRepository;

    public void add(MarketOrderDto dto){
        List<OrderItemDto> itemsDto = marketApiClient.getOrderItemList(dto.getId());
        List<PayoutCandidateItem> candidateItemList = new ArrayList<>();

        for(OrderItemDto item : itemsDto){
            PayoutMember seller = payoutMemberRepository.findById(item.getSellerId()).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
            PayoutMember buyer = payoutMemberRepository.findById(item.getBuyerId()).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
            PayoutMember holder = payoutMemberRepository.findById(2).orElseThrow(() -> new DomainException("404-1", "회원을 찾을 수 없습니다."));
            PayoutCandidateItem reciverPayoutCandidate = new PayoutCandidateItem(
                    buyer,
                    seller,
                    item.getOrderId(),
                    item.getProductName(),
                    PayoutCandidateItem.EventType.판매_대금,
                    item.getSalePriceWithoutFee()
            );

            PayoutCandidateItem holderPayoutCandidate = new PayoutCandidateItem(
                    holder,
                    buyer,
                    item.getOrderId(),
                    item.getProductName(),
                    PayoutCandidateItem.EventType.수수료,
                    item.getPayoutFee()
            );

            candidateItemList.add(reciverPayoutCandidate);
            candidateItemList.add(holderPayoutCandidate);
        }
        payoutCandidateItemRepository.saveAll(candidateItemList);
    }
}
