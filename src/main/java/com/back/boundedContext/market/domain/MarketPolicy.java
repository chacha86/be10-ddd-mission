package com.back.boundedContext.market.domain;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class MarketPolicy {
    public static final int PRODUCT_PAYOUT_RATE = 90;
}
