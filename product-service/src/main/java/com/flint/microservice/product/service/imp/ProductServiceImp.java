package com.flint.microservice.product.service.imp;

import com.flint.microservice.product.ProductRepository;
import com.flint.microservice.product.dto.ProductRequest;
import com.flint.microservice.product.dto.ProductResponse;
import com.flint.microservice.product.model.Product;
import com.flint.microservice.product.service.ProductService;
import com.flint.microservice.product.utils.mapToProductResponse;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.flint.microservice.product.utils.mapToProductResponse.mapToProductResponse;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .sku(productRequest.sku())
                .category(productRequest.category())
                .imageUrl(productRequest.imageUrl())
                .build();
        Product savedProduct =  productRepository.save(product);
        log.info("Product {} is saved", savedProduct.getId());
        return mapToProductResponse(savedProduct);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getProducts() {

        return productRepository.findAll()
                .stream()
                .map(mapToProductResponse::mapToProductResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return mapToProductResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());
        product.setSku(productRequest.sku());
        product.setCategory(productRequest.category());
        product.setImageUrl(productRequest.imageUrl());
        Product updatedProduct = productRepository.save(product);
        log.info("Product {} is updated", updatedProduct.getId());
        return mapToProductResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productRepository.delete(product);
        log.info("Product {} is deleted", id);
    }

}
