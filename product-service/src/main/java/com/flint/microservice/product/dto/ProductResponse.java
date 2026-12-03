package com.flint.microservice.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(String id,
                              String name,
                              String description,
                              BigDecimal price,
                              String sku,
                              String category,
                              String imageUrl,
                              LocalDateTime createdAt,
                              LocalDateTime updatedAt) { }
