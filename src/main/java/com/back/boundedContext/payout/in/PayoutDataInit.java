package com.back.boundedContext.payout.in;

import com.back.boundedContext.payout.app.PayoutFacade;
import com.back.boundedContext.payout.domain.PayoutPolicy;
import com.back.standard.ut.Util;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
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

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 개발 환경에서 결제 직후에도 대기 기간이 지난 정산 후보의 수집 과정을 실습할 수 있게 한다.
 */
@Slf4j
@Configuration
@Profile("dev")
public class PayoutDataInit {
    private final PayoutDataInit self;
    private final PayoutFacade payoutFacade;
    private final JobOperator jobOperator;
    private final Job payoutCollectItemsJob;

    public PayoutDataInit(
            @Lazy PayoutDataInit self,
            PayoutFacade payoutFacade,
            JobOperator jobOperator,
            Job payoutCollectItemsJob
    ) {
        this.self = self;
        this.payoutFacade = payoutFacade;
        this.jobOperator = jobOperator;
        this.payoutCollectItemsJob = payoutCollectItemsJob;
    }

    /**
     * Market의 초기 주문 결제와 정산 후보 저장이 끝난 뒤 실행한다.
     * Spring 프록시인 {@code self}를 통해 날짜 조정과 직접 수집을 각각 커밋한 뒤
     * 남은 후보를 수집하도록 Job을 시작한다.
     */
    @Bean
    @Order(4)
    public ApplicationRunner payoutDataInitApplicationRunner() {
        return args -> {
            self.forceMakePayoutReadyCandidatesItems();
            self.collectPayoutItemsMore();
            self.runCollectPayoutItemsBatchJob();
        };
    }

    /**
     * 미처리 정산 후보의 결제 시각을 현재 시각 기준으로 {@code (대기 일수 + 1)}일 전으로 옮긴다.
     * 대기 일수는 {@code application.yml}의 {@code custom.payout.readyWaitingDays}에서 읽어
     * {@link PayoutPolicy#PAYOUT_READY_WAITING_DAYS}에 저장한 값이다.
     *
     * <p>수집 기준일의 자정 이전에 결제된 후보만 조회하므로 대기 일수보다 하루를 더 뺀다.
     * 실습용 변경 메서드를 엔티티에 추가하지 않도록 리플렉션을 사용하며,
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
     * 배치 실행 전에 {@link PayoutFacade#collectPayoutItemsMore(int)}를 직접 호출해
     * 지정한 한도 내에서 정산 후보를 먼저 수집한다. 배치의 {@code WRITE_COUNT}에는
     * 이후 Tasklet이 직접 처리한 건수만 집계된다.
     */
    @Transactional
    public void collectPayoutItemsMore() {
        payoutFacade.collectPayoutItemsMore(4);
    }

    /**
     * 앱을 시작할 때마다 실행을 요청한다. Spring Batch는 Job 이름과 식별 파라미터인
     * {@code runDate}를 조합해 같은 날짜의 작업인지 판단한다.
     *
     * <p>같은 DB에 오늘의 완료 기록이 있으면 Step을 실행하기 전에
     * {@link JobInstanceAlreadyCompleteException}이 발생한다. 날짜가 바뀌면 새 JobInstance가 된다.
     * 이 검사는 Job 시작에만 적용되며, 앞서 Facade를 직접 호출하는 단계와는 별개다.
     */
    public void runCollectPayoutItemsBatchJob() {
        JobParameters jobParameters = new JobParametersBuilder()
                .addString("runDate", LocalDate.now().toString())
                .toJobParameters();

        try {
            jobOperator.start(payoutCollectItemsJob, jobParameters);
        } catch (JobInstanceAlreadyCompleteException e) {
            log.info("Job instance already complete: {}", jobParameters);
        } catch (JobExecutionAlreadyRunningException e) {
            log.warn("Job execution already running: {}", jobParameters);
        } catch (InvalidJobParametersException e) {
            log.error("Invalid job parameters", e);
        } catch (JobRestartException e) {
            log.error("Job restart failed", e);
        }
    }
}
