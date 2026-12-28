package com.back.boundedContext.market.out;

import com.back.boundedContext.market.domain.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Integer> {
}
