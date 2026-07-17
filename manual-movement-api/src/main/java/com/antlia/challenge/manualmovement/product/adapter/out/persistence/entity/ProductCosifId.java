package com.antlia.challenge.manualmovement.product.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ProductCosifId implements Serializable {

    @Column(name = "COD_PRODUTO", nullable = false, length = 4)
    private String productCode;

    @Column(name = "COD_COSIF", nullable = false, length = 11)
    private String cosifCode;

    protected ProductCosifId() {
    }

    public ProductCosifId(String productCode, String cosifCode) {
        this.productCode = productCode;
        this.cosifCode = cosifCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getCosifCode() {
        return cosifCode;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCosifId that)) {
            return false;
        }
        return Objects.equals(productCode, that.productCode)
            && Objects.equals(cosifCode, that.cosifCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productCode, cosifCode);
    }
}
