package com.antlia.challenge.manualmovement.product.domain.port;

import com.antlia.challenge.manualmovement.product.domain.model.Product;
import com.antlia.challenge.manualmovement.product.domain.model.ProductCosif;

import java.util.List;
import java.util.Optional;

public interface ProductCatalogRepository {

    List<Product> findAllProducts();

    List<ProductCosif> findCosifsByProductCode(String productCode);

    Optional<Product> findProductByCode(String productCode);

    Optional<ProductCosif> findCosifByProductAndCode(String productCode, String cosifCode);
}
