package com.back.boundedContext.payout.in;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Profile("prod")
@RequiredArgsConstructor
@Slf4j
public class PayoutScheduler {
    private final JobOperator jobOperator;
    private final Job payoutCollectJob;

    @Scheduled(cron = "0 0 1,4,22 * * *", zone = "Asia/Seoul")
    public void runPayoutJob() throws Exception {
        JobParameters jobParameters = new JobParametersBuilder()
                .addString("runDateTime", LocalDateTime.now().toString())
                .toJobParameters();

        log.info("정산 배치 시작");
        jobOperator.start(payoutCollectJob, jobParameters);
    }
}