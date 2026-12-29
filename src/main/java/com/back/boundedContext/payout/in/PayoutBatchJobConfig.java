package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.facade.PayoutFacade;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.PlatformTransactionManager;

@RequiredArgsConstructor
@Configuration
public class PayoutBatchJobConfig {

    private static final int CHUNK_SIZE = 10;

    private final PayoutFacade payoutFacade;
    private final PlatformTransactionManager transactionManager;

    @Bean
    public Job payoutCollectItemsAndCompletePayoutsJob(
            JobRepository jobRepository,
            @Qualifier("collectPayoutItemsStep") Step payoutCollectItemsStep,
            @Qualifier("completePayoutStep") Step completePayoutStep
    ) {
        return new JobBuilder("payoutJob", jobRepository)
                .start(payoutCollectItemsStep)
                .next(completePayoutStep)
                .build();
    }

    @Bean
    public Step collectPayoutItemsStep(JobRepository jobRepository) {
        return new StepBuilder("payoutCollectItemsStep", jobRepository)
                .tasklet((contribution, _) -> {
                    int processedCount = payoutFacade.collectPayoutItemsMore(CHUNK_SIZE);

                    contribution.incrementWriteCount(processedCount);

                    return processedCount < CHUNK_SIZE
                            ? RepeatStatus.FINISHED
                            : RepeatStatus.CONTINUABLE;
                }, transactionManager)
                .build();
    }

    @Bean
    public Step completePayoutStep(JobRepository jobRepository) {
        return new StepBuilder("completePayoutStep", jobRepository)
                .tasklet((contribution, _) -> {
                    int processedCount = payoutFacade.completePayoutsMore(CHUNK_SIZE);

                    contribution.incrementWriteCount(processedCount);

                    return processedCount < CHUNK_SIZE
                            ? RepeatStatus.FINISHED
                            : RepeatStatus.CONTINUABLE;
                }, transactionManager)
                .build();
    }
}
