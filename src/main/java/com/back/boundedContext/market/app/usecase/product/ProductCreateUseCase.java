package com.back.boundedContext.market.app.usecase.product;

import com.back.boundedContext.market.app.usecase.product.command.ProductCreateCommand;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.market.domain.Product;
import com.back.boundedContext.market.out.repository.MarketMemberRepository;
import com.back.boundedContext.market.out.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductCreateUseCase {

    private final ProductRepository productRepository;
    private final MarketMemberRepository marketMemberRepository;

    public Product createProduct(ProductCreateCommand command) {
        MarketMember seller = marketMemberRepository.getReferenceById(command.sellerId());

        Product product = new Product(
                seller,
                command.sourceTypeCode(),
                command.sourceId(),
                command.name(),
                command.description(),
                command.price(),
                command.salePrice()
        );

        return productRepository.save(product);
    }
}
