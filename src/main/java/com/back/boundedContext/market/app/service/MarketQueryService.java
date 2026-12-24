package com.back.boundedContext.market.app.service;

import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.boundedContext.market.out.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarketQueryService {

    private final ProductRepository productRepository;
    private final MarketMemberRepository marketMemberRepository;

    public long countProducts() {
        return productRepository.count();
    }

    public Optional<MarketMember> findMemberByUsername(String username) {
        return marketMemberRepository.findByUsername(username);
    }
}