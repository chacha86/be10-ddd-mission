package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.boundedContext.market.out.MarketProductRepository;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import org.springframework.stereotype.Service;

@Service
public class MarketSupport {

    private final MarketProductRepository marketProductRepository;
    private final MarketMemberRepository marketMemberRepository;

    public MarketSupport(MarketProductRepository marketProductRepository, MarketMemberRepository marketMemberRepository) {
        this.marketProductRepository = marketProductRepository;
        this.marketMemberRepository = marketMemberRepository;
    }

    public long count(){
        return marketProductRepository.count();
    }

    public MarketMember findMemberByUsername(String username){
        return marketMemberRepository.findByUsername(username).orElseThrow(() -> new DomainException("401-1", "회원을 찾을 수 없습니다."));
    }

    public Product findProductById(int id){
        return marketProductRepository.findById(id).orElseThrow(() -> new DomainException("404-1", "상품을 찾을 수 없습니다."));
    }
}
