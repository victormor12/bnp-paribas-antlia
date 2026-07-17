package com.antlia.challenge.manualmovement.product.adapter.out.persistence;

import com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity.ProductCosifEntity;
import com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity.ProductEntity;
import com.antlia.challenge.manualmovement.product.adapter.out.persistence.repository.SpringDataProductCosifRepository;
import com.antlia.challenge.manualmovement.product.adapter.out.persistence.repository.SpringDataProductRepository;
import com.antlia.challenge.manualmovement.product.domain.model.Product;
import com.antlia.challenge.manualmovement.product.domain.model.ProductCosif;
import com.antlia.challenge.manualmovement.product.domain.port.ProductCatalogRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaProductCatalogRepository implements ProductCatalogRepository {

    private final SpringDataProductRepository productRepository;
    private final SpringDataProductCosifRepository productCosifRepository;

    public JpaProductCatalogRepository(
        SpringDataProductRepository productRepository,
        SpringDataProductCosifRepository productCosifRepository
    ) {
        this.productRepository = productRepository;
        this.productCosifRepository = productCosifRepository;
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAllByOrderByCodeAsc()
            .stream()
            .map(this::toDomainProduct)
            .toList();
    }

    @Override
    public List<ProductCosif> findCosifsByProductCode(String productCode) {
        return productCosifRepository.findByIdProductCodeOrderByIdCosifCodeAsc(productCode)
            .stream()
            .map(this::toDomainProductCosif)
            .toList();
    }

    @Override
    public Optional<Product> findProductByCode(String productCode) {
        return productRepository.findById(productCode).map(this::toDomainProduct);
    }

    @Override
    public Optional<ProductCosif> findCosifByProductAndCode(String productCode, String cosifCode) {
        return productCosifRepository.findByIdProductCodeAndIdCosifCode(productCode, cosifCode)
            .map(this::toDomainProductCosif);
    }

    private Product toDomainProduct(ProductEntity entity) {
        return new Product(entity.getCode(), entity.getDescription(), entity.getStatus());
    }

    private ProductCosif toDomainProductCosif(ProductCosifEntity entity) {
        return new ProductCosif(
            entity.getId().getProductCode(),
            entity.getId().getCosifCode(),
            entity.getClassificationCode(),
            entity.getStatus()
        );
    }
}
