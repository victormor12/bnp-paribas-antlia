package com.antlia.challenge.manualmovement.product.adapter.out.persistence.repository;

import com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity.ProductCosifEntity;
import com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity.ProductCosifId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataProductCosifRepository extends JpaRepository<ProductCosifEntity, ProductCosifId> {

    List<ProductCosifEntity> findByIdProductCodeOrderByIdCosifCodeAsc(String productCode);

    Optional<ProductCosifEntity> findByIdProductCodeAndIdCosifCode(String productCode, String cosifCode);
}
