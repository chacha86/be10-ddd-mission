package com.back;

import com.back.boundedContext.market.app.MarketFacade;
import com.back.shared.cash.out.CashApiClient;
import com.back.shared.market.out.MarketApiClient;
import com.back.shared.market.out.TossPaymentsService;
import com.back.shared.member.out.MemberApiClient;
import com.back.shared.post.out.PostApiClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestClient;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {
                "server.address=127.0.0.1",
                "spring.datasource.url=jdbc:h2:mem:orderPayment;MODE=MySQL;DB_CLOSE_DELAY=-1",
                "spring.jpa.hibernate.ddl-auto=create-drop"
        }
)
class OrderPaymentTests {
    @Autowired
    private MarketFacade marketFacade;

    @MockitoBean
    private TossPaymentsService tossPaymentsService;

    @Value("${local.server.port}")
    private int port;

    @Test
    @DisplayName("3번 주문을 PG로 25,000원 결제하면 결제 요청 시각과 완료 시각이 저장된다")
    void confirmPayment() {
        // given
        var order = marketFacade.findOrderById(3).orElseThrow();
        assertThat(order.isPaid()).isFalse();
        assertThat(order.getSalePrice()).isEqualTo(25_000L);

        when(tossPaymentsService.confirmCardPayment("fake", "order-3-demo", 25_000L))
                .thenReturn(Map.of("status", "DONE"));

        // when
        RestClient.create("http://127.0.0.1:" + port)
                .post()
                .uri("/api/v1/market/orders/3/payment/confirm/by/tossPayments")
                .body(Map.of(
                        "paymentKey", "fake",
                        "orderId", "order-3-demo",
                        "amount", 25_000
                ))
                .retrieve()
                .toBodilessEntity();

        // then
        verify(tossPaymentsService).confirmCardPayment("fake", "order-3-demo", 25_000L);
        var paidOrder = marketFacade.findOrderById(3).orElseThrow();
        assertThat(paidOrder.getRequestPaymentDate()).isNotNull();
        assertThat(paidOrder.getPaymentDate()).isNotNull();
    }

    @TestConfiguration
    static class TestApiConfig {
        // 초기 데이터를 만들기 전에 내부 API 호출을 테스트 서버의 실제 포트로 연결한다.
        @Bean
        @Order(0)
        ApplicationRunner useTestServer(Environment env, MemberApiClient member,
                                        PostApiClient post, CashApiClient cash, MarketApiClient market) {
            return args -> {
                String baseUrl = "http://127.0.0.1:" + env.getRequiredProperty("local.server.port") + "/api/v1";
                ReflectionTestUtils.setField(member, "restClient", RestClient.create(baseUrl + "/member/members"));
                ReflectionTestUtils.setField(post, "restClient", RestClient.create(baseUrl + "/post"));
                ReflectionTestUtils.setField(cash, "restClient", RestClient.create(baseUrl + "/cash"));
                ReflectionTestUtils.setField(market, "restClient", RestClient.create(baseUrl + "/market"));
            };
        }
    }
}
