package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.PayoutFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 대기 기간이 지난 정산 후보를 수령인별 정산서에 담는 배치 작업을 구성한다.
 * 후보 조회와 정산 항목 생성은 기존 {@link PayoutFacade#collectPayoutItemsMore(int)}에 맡긴다.
 */
@Configuration
@RequiredArgsConstructor
public class PayoutCollectItemsBatchJobConfig {
    /**
     * Tasklet이 한 번에 수집할 수 있는 최대 후보 수.
     * {@link PayoutFacade#collectPayoutItemsMore(int)}의 {@code limit}으로 전달되며,
     * 수집할 후보가 더 있으면 같은 Job 안에서 Tasklet을 반복한다.
     */
    private static final int CHUNK_SIZE = 10;

    private final PayoutFacade payoutFacade;

    /**
     * 정산 항목을 수집하는 Step 하나로 Job을 구성한다.
     * Job과 Step의 실행 이력은 JobRepository를 통해 배치 메타데이터 테이블에 기록된다.
     */
    @Bean
    public Job payoutCollectItemsJob(JobRepository jobRepository, Step payoutCollectItemsStep) {
        return new JobBuilder("payoutCollectItemsJob", jobRepository)
                .start(payoutCollectItemsStep)
                .build();
    }

    /**
     * Tasklet이 {@link #CHUNK_SIZE} 한도 내에서 실제로 처리한 건수를 Step의 {@code WRITE_COUNT}에 더한다.
     * 처리 건수가 양수이면 {@link RepeatStatus#CONTINUABLE}을 반환해 다음 후보를 조회하고,
     * 처리할 후보가 없으면 {@link RepeatStatus#FINISHED}를 반환해 수집을 끝낸다.
     */
    @Bean
    public Step payoutCollectItemsStep(JobRepository jobRepository) {
        return new StepBuilder("payoutCollectItemsStep", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    int processedCount = payoutFacade.collectPayoutItemsMore(CHUNK_SIZE).getData();

                    if (processedCount == 0) {
                        return RepeatStatus.FINISHED;
                    }

                    contribution.incrementWriteCount(processedCount);
                    return RepeatStatus.CONTINUABLE;
                })
                .build();
    }
}
