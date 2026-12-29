package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.PayoutFacade;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.standard.ut.Util;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 개발 환경에서 결제 직후에도 대기 기간이 지난 정산 후보의 수집 과정을 실습할 수 있게 한다.
 */
@Configuration
@Profile("dev")
public class PayoutDataInit {
    private final PayoutDataInit self;
    private final PayoutFacade payoutFacade;

    public PayoutDataInit(@Lazy PayoutDataInit self, PayoutFacade payoutFacade) {
        this.self = self;
        this.payoutFacade = payoutFacade;
    }

    /**
     * Market의 초기 주문 결제와 정산 후보 저장이 끝난 뒤 실행한다.
     * Spring 프록시인 {@code self}를 통해 호출해 날짜 조정과 수집을 각각 트랜잭션으로 처리한다.
     */
    @Bean
    @Order(4)
    public ApplicationRunner payoutDataInitApplicationRunner() {
        return args -> {
            self.forceMakePayoutReadyCandidatesItems();
            self.collectPayoutItemsMore();
        };
    }

    /**
     * 대기 기간이 14일이면 미처리 후보의 결제 시각을 15일 전으로 옮긴다.
     * 실습을 위해 엔티티에 결제 시각 변경 메서드를 추가하지 않도록 리플렉션을 사용한다.
     * 이미 정산서에 담긴 후보의 결제 시각은 유지한다.
     */
    @Transactional
    public void forceMakePayoutReadyCandidatesItems() {
        LocalDateTime paymentDate = LocalDateTime.now().minusDays(PayoutPolicy.PAYOUT_READY_WAITING_DAYS + 1);
        payoutFacade.findPayoutCandidateItems().stream()
                .filter(candidate -> candidate.getPayoutItem() == null)
                .forEach(candidate -> Util.reflection.setField(candidate, "paymentDate", paymentDate));
    }

    /**
     * 1번 주문의 상품 4개에서 나온 후보 8건을 세 번에 나누어 수집한다.
     * 처리된 후보는 다음 조회에서 빠지므로 마지막 2건까지 담으면 남은 후보는 0건이다.
     */
    @Transactional
    public void collectPayoutItemsMore() {
        payoutFacade.collectPayoutItemsMore(4);
        payoutFacade.collectPayoutItemsMore(2);
        payoutFacade.collectPayoutItemsMore(2);
    }
}
