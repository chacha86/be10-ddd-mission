package com.back.boundedContext.payout.domain;

public enum PayoutEventType {
    // 플랫폼이 받는 수수료
    정산__상품판매_수수료,
    // 판매자가 받는 판매 대금
    정산__상품판매_대금
}
