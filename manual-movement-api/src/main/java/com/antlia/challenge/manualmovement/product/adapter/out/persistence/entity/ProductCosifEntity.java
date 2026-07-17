package com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "PRODUTO_COSIF")
public class ProductCosifEntity {

    @EmbeddedId
    private ProductCosifId id;

    @Column(name = "COD_CLASSIFICACAO", length = 6)
    private String classificationCode;

    @Column(name = "STA_STATUS", length = 1)
    private String status;

    protected ProductCosifEntity() {
    }

    public ProductCosifEntity(ProductCosifId id, String classificationCode, String status) {
        this.id = id;
        this.classificationCode = classificationCode;
        this.status = status;
    }

    public ProductCosifId getId() {
        return id;
    }

    public String getClassificationCode() {
        return classificationCode;
    }

    public String getStatus() {
        return status;
    }
}
