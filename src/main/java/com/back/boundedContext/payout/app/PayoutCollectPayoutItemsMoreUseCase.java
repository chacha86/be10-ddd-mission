package com.back.boundedContext.payout.app;

import com.back.boundedContext.payout.domain.Payout;
import com.back.boundedContext.payout.domain.PayoutCandidateItem;
import com.back.boundedContext.payout.domain.PayoutItem;
import com.back.boundedContext.payout.domain.PayoutMember;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.boundedContext.payout.out.PayoutCandidateItemRepository;
import com.back.boundedContext.payout.out.PayoutRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 결제 후 대기 기간이 지난 정산 후보({@link PayoutCandidateItem})를
 * 수령인별 정산서({@link Payout})에 정산 항목({@link PayoutItem})으로 추가한다.
 *
 * <p>예를 들어 한 주문 상품에서 나온 수수료는 system의 정산서에,
 * 판매 대금은 판매자의 정산서에 담긴다. 실제 지갑 간 이체는 정산 집행 단계에서 처리한다.
 */
@Service
@RequiredArgsConstructor
public class PayoutCollectPayoutItemsMoreUseCase {
    private final PayoutRepository payoutRepository;
    private final PayoutCandidateItemRepository payoutCandidateItemRepository;

    /**
     * 이번에 조회한 후보를 수령인별로 묶어 각 회원의 미집행 정산서를 한 번씩 조회한다.
     * {@link Payout#addItem}이 정산 항목을 만들고 정산서 총액을 늘린다.
     *
     * <p>원래 후보에도 새 항목을 연결해 다음 수집에서 같은 금액을 다시 더하지 않도록 한다.
     * 두 변경은 {@link PayoutFacade#collectPayoutItemsMore(int)}의 트랜잭션에서 함께 저장된다.
     *
     * @param limit 한 번에 처리할 최대 후보 수
     * @return 이번에 추가한 정산 항목 수를 담은 결과. 처리할 후보가 없으면 건수는 0이다.
     */
    public RsData<Integer> collectPayoutItemsMore(int limit) {
        List<PayoutCandidateItem> candidates = findPayoutReadyCandidateItems(limit);

        if (candidates.isEmpty()) {
            return new RsData<>("200-1", "더 이상 정산에 추가할 항목이 없습니다.", 0);
        }

        candidates.stream()
                .collect(Collectors.groupingBy(PayoutCandidateItem::getPayee))
                .forEach((payee, candidateItems) -> {
                    Payout payout = findActiveByPayee(payee).orElseThrow();

                    for (PayoutCandidateItem candidate : candidateItems) {
                        PayoutItem payoutItem = payout.addItem(
                                candidate.getEventType(),
                                candidate.getRelTypeCode(),
                                candidate.getRelId(),
                                candidate.getPaymentDate(),
                                candidate.getPayer(),
                                candidate.getPayee(),
                                candidate.getAmount()
                        );

                        candidate.setPayoutItem(payoutItem);
                    }
                });

        return new RsData<>(
                "201-1",
                "%d건의 정산데이터가 생성되었습니다.".formatted(candidates.size()),
                candidates.size()
        );
    }

    /**
     * 오늘 날짜에서 {@link PayoutPolicy#PAYOUT_READY_WAITING_DAYS}에 지정된 일수를 빼서 기준일을 구한다.
     * 기준일 자정 이전에 결제되었고 아직 정산 항목과 연결되지 않은 후보만 조회한다.
     *
     * <p>처리된 후보는 {@code payoutItem}이 채워지면서 조회 결과에서 빠진다.
     * 이때 페이지 번호까지 늘리면 남은 후보를 건너뛰므로 매번 첫 페이지부터 읽는다.
     *
     * @param limit 한 번에 조회할 수 있는 최대 {@link PayoutCandidateItem} 수 (배치 호출 시 청크 크기인 {@code CHUNK_SIZE})
     */
    private List<PayoutCandidateItem> findPayoutReadyCandidateItems(int limit) {
        LocalDateTime cutoff = LocalDate.now()
                .minusDays(PayoutPolicy.PAYOUT_READY_WAITING_DAYS)
                .atStartOfDay();

        return payoutCandidateItemRepository.findByPayoutItemIsNullAndPaymentDateBeforeOrderByPayeeAscIdAsc(
                cutoff, PageRequest.of(0, limit)
        );
    }

    /**
     * 회원 가입 시 미리 만들어 둔 정산서 중 아직 집행하지 않은 정산서를 찾는다.
     * 집행이 끝난 정산서에는 새 항목을 추가하지 않는다.
     */
    private Optional<Payout> findActiveByPayee(PayoutMember payee) {
        return payoutRepository.findByPayeeAndPayoutDateIsNull(payee);
    }
}
