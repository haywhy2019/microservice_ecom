package com.flint.microservice.product.utils;

import com.flint.microservice.product.dto.ProductResponse;
import com.flint.microservice.product.model.Product;

public class mapToProductResponse {

    private mapToProductResponse() {
    }

    public static ProductResponse mapToProductResponse(Product product) {
        return new ProductResponse(
                String.valueOf(product.getId()),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getSku(),
                product.getCategory(),
                product.getImageUrl(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
