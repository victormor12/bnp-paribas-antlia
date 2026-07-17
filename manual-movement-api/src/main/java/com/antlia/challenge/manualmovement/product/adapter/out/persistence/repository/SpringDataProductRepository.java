package com.antlia.challenge.manualmovement.product.adapter.out.persistence.repository;

import com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataProductRepository extends JpaRepository<ProductEntity, String> {

    List<ProductEntity> findAllByOrderByCodeAsc();
}
