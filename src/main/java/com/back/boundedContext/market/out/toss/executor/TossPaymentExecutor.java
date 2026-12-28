package com.back.boundedContext.market.out.toss.executor;

import com.back.boundedContext.market.app.usecase.order.command.PaymentConfirmCommand;
import com.back.boundedContext.market.domain.PaymentExecutionResult;
import com.back.boundedContext.market.out.toss.exception.PSPConfirmationException;
import com.back.boundedContext.market.out.toss.exception.TossPaymentError;
import com.back.boundedContext.market.out.toss.response.TossPaymentConfirmationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.TimeoutException;
import java.util.function.Predicate;

@Component
@RequiredArgsConstructor
public class TossPaymentExecutor {

    private final RestClient tossPaymentRestClient;
    private final ObjectMapper objectMapper;
    public String URL = "/v1/payments/confirm";


    // TODO: 추후 에러 핸들링 추가 할 것
    public PaymentExecutionResult execute(PaymentConfirmCommand command) {
        TossPaymentConfirmationResponse body = tossPaymentRestClient.post()
                .uri(URL)
                .header("Idempotency-key", command.orderId())
                .body(PaymentConfirmCommandToJson(command))
                .retrieve()
                .onStatus(isErrorHttpStatus(), mapTossFailureToException())
                .body(TossPaymentConfirmationResponse.class);

        return body.toResult();
    }

    private static String PaymentConfirmCommandToJson(PaymentConfirmCommand command) {
        return """
                {
                    "paymentKey": "%s",
                    "orderId": "%s",
                    "amount": "%s"
                }
                """.formatted(command.paymentKey(),
                command.orderId(),
                command.amount()).replaceAll("\\s+", "");
    }

    private static Predicate<HttpStatusCode> isErrorHttpStatus() {
        return statusCode ->
                statusCode.is4xxClientError() || statusCode.is5xxServerError();
    }

    private RestClient.ResponseSpec.ErrorHandler mapTossFailureToException() {
        return (_, response) -> {
            TossPaymentConfirmationResponse.TossFailureResponse failure =
                    objectMapper.readValue(
                            response.getBody(),
                            TossPaymentConfirmationResponse.TossFailureResponse.class
                    );

            throw createPSPException(getTossPaymentError(failure));
        };
    }

    private static TossPaymentError getTossPaymentError(
            TossPaymentConfirmationResponse.TossFailureResponse failure
    ) {
        return TossPaymentError.get(failure.getCode());
    }

    private static PSPConfirmationException createPSPException(TossPaymentError error) {
        return PSPConfirmationException.builder()
                .errorCode(error.name())
                .message(error.getDescription())
                .isSuccess(error.isSuccess())
                .isFailure(error.isFailure())
                .isUnknown(error.isUnknown())
                .isRetryable(error.isRetryableError())
                .build();
    }

    private static boolean isPSPRetryableError(Throwable throwable) {
        return throwable instanceof PSPConfirmationException pspException
                && pspException.isRetryable();
    }

    private static boolean isTimeoutError(Throwable throwable) {
        return throwable instanceof TimeoutException;
    }
}
