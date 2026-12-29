package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.facade.PayoutFacade;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.boundedContext.payout.domain.entity.PayoutCandidateItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Configuration
@Profile("dev")
@Slf4j
public class PayoutDataInit {

    private final PayoutDataInit self;
    private final PayoutFacade payoutFacade;
    private final PayoutPolicy payoutPolicy;
    private final JobOperator jobOperator;
    private final Job payoutCollectItemsJob;

    public PayoutDataInit(
            @Lazy PayoutDataInit self,
            PayoutFacade payoutFacade,
            PayoutPolicy payoutPolicy,
            JobOperator jobOperator,
            Job payoutCollectItemsJob
    ) {
        this.self = self;
        this.payoutFacade = payoutFacade;
        this.payoutPolicy = payoutPolicy;
        this.jobOperator = jobOperator;
        this.payoutCollectItemsJob = payoutCollectItemsJob;
    }

    @Bean
    @Order(4)
    public ApplicationRunner payoutDataInitApplicationRunner() {
        return args -> {
            self.forceMakePayoutReadyCandidateItems();
            self.collectPayoutItemsMore();
            self.runCollectPayoutItemsBatchJob();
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
    }

    public void runCollectPayoutItemsBatchJob() {

        JobParameters jobParameters = new JobParametersBuilder()
                .addString(
                        "runDate",
                        LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
                )
                .toJobParameters();

        try {
            JobExecution execution = jobOperator.start(
                    payoutCollectItemsJob,
                    jobParameters
            );

        } catch (JobInstanceAlreadyCompleteException e) {
            log.error("Job instance already complete", e);

        } catch (JobExecutionAlreadyRunningException e) {
            log.error("Job execution already running", e);

        } catch (InvalidJobParametersException e) {
            log.error("Invalid job parameters", e);

        } catch (JobRestartException e) {
            log.error("Job restart exception", e);
        }
    }
}