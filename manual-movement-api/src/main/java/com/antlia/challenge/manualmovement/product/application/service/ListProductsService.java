package com.antlia.challenge.manualmovement.product.application.service;

import com.antlia.challenge.manualmovement.product.application.dto.ProductResult;
import com.antlia.challenge.manualmovement.product.application.usecase.ListProductsUseCase;
import com.antlia.challenge.manualmovement.product.domain.port.ProductCatalogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ListProductsService implements ListProductsUseCase {

    private final ProductCatalogRepository productCatalogRepository;

    public ListProductsService(ProductCatalogRepository productCatalogRepository) {
        this.productCatalogRepository = productCatalogRepository;
    }

    @Override
    public List<ProductResult> execute() {
        return productCatalogRepository.findAllProducts()
            .stream()
            .map(product -> new ProductResult(
                product.code(),
                product.description(),
                product.status()
            ))
            .toList();
    }
}
