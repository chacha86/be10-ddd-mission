package com.back.boundedContext.market.app.usecase;

public record ProductCreateCommand(
        int sellerId,
        String sourceTypeCode,
        int sourceId,
        String name,
        String description,
        long price,
        long salePrice
) {
}
