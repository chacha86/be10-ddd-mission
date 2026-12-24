package com.back.boundedContext.market.app.usecase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.MarketMemberRepository;
import com.back.boundedContext.market.out.MarketProductRepository;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.post.dto.PostDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketSaveProductUseCase {

    private final MarketProductRepository marketProductRepository;
    private final MarketMemberRepository marketMemberRepository;

    public Product save(PostDto postDto, long price){
        MarketMember member = marketMemberRepository.findById(postDto.getAuthorId()).orElseThrow(() -> new DomainException("404-3", "맴버가 존재하지 않습니다"));
        Product saved = marketProductRepository.save(new Product(
                member,
                "Post",
                postDto.getId(),
                postDto.getTitle(),
                postDto.getContent(),
                price,
                price
        ));
        return saved;
    }
}
