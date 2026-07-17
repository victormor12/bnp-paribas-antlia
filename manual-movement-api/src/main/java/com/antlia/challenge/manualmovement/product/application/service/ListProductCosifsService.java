package com.antlia.challenge.manualmovement.product.application.service;

import com.antlia.challenge.manualmovement.product.application.dto.ProductCosifResult;
import com.antlia.challenge.manualmovement.product.application.usecase.ListProductCosifsUseCase;
import com.antlia.challenge.manualmovement.product.domain.port.ProductCatalogRepository;
import com.antlia.challenge.manualmovement.shared.application.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ListProductCosifsService implements ListProductCosifsUseCase {

    private final ProductCatalogRepository productCatalogRepository;

    public ListProductCosifsService(ProductCatalogRepository productCatalogRepository) {
        this.productCatalogRepository = productCatalogRepository;
    }

    @Override
    public List<ProductCosifResult> execute(String productCode) {
        productCatalogRepository.findProductByCode(productCode)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found for code " + productCode));

        return productCatalogRepository.findCosifsByProductCode(productCode)
            .stream()
            .map(productCosif -> new ProductCosifResult(
                productCosif.productCode(),
                productCosif.cosifCode(),
                productCosif.classificationCode(),
                productCosif.status(),
                productCosif.displayLabel()
            ))
            .toList();
    }
}
