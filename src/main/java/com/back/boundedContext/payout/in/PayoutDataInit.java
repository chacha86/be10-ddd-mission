package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.facade.PayoutFacade;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.Objects;

@Configuration
@Profile("dev")
public class PayoutDataInit {

    private final PayoutDataInit self;
    private final PayoutFacade payoutFacade;
    private final PayoutPolicy payoutPolicy;

    public PayoutDataInit(
            @Lazy PayoutDataInit self,
            PayoutFacade payoutFacade,
            PayoutPolicy payoutPolicy
    ) {
        this.self = self;
        this.payoutFacade = payoutFacade;
        this.payoutPolicy = payoutPolicy;
    }

    @Bean
    @Order(4)
    public ApplicationRunner payoutDataInitApplicationRunner() {
        return args -> {
            self.forceMakePayoutReadyCandidateItems();
            self.collectPayoutItemsMore();
        };
    }

    @Transactional
    public void forceMakePayoutReadyCandidateItems() {
        LocalDateTime paymentDate = LocalDateTime.now()
                .minusDays(payoutPolicy.getReadyWaitingDays() + 1);

        Field field = Objects.requireNonNull(
                ReflectionUtils.findField(PayoutCandidateItem.class, "paymentDate")
        );

        ReflectionUtils.makeAccessible(field);

        payoutFacade.findPayoutCandidateItems()
                .forEach(item -> ReflectionUtils.setField(field, item, paymentDate));
    }

    public void collectPayoutItemsMore() {
        payoutFacade.collectPayoutItemsMore(4);
        payoutFacade.collectPayoutItemsMore(2);
        payoutFacade.collectPayoutItemsMore(2);
        payoutFacade.collectPayoutItemsMore(2);
    }
}