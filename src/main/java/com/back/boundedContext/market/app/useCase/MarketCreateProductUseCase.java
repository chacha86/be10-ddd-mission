package com.back.boundedContext.market.app.useCase;

import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarketCreateProductUseCase {
    private final ProductRepository productRepository;

    public Product createProduct(
            MarketMember seller, //판매자
            String sourceTypeCode, // 출처 타입
            int sourceId, //상품 번호
            String name, //상품 소개
            String description, // 상세 설명
            long price, //상품 가격
            long salePrice // 할인
    ) {
        Product product = new Product(
                seller,
                sourceTypeCode,
                sourceId,
                name,
                description,
                price,
                salePrice
        );

        return productRepository.save(product);
    }
}
