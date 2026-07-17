package com.antlia.challenge.manualmovement.product.domain.model;

import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;

import java.util.Objects;

public final class ProductCosif {

    private static final String ACTIVE_STATUS = "A";

    private final String productCode;
    private final String cosifCode;
    private final String classificationCode;
    private final String status;

    public ProductCosif(String productCode, String cosifCode, String classificationCode, String status) {
        this.productCode = requireText(productCode, "Product code is required");
        this.cosifCode = requireText(cosifCode, "Cosif code is required");
        this.classificationCode = requireNullableText(classificationCode, "Cosif classification must not be blank");
        this.status = requireNullableText(status, "Cosif status must not be blank");
    }

    public String productCode() {
        return productCode;
    }

    public String cosifCode() {
        return cosifCode;
    }

    public String classificationCode() {
        return classificationCode;
    }

    public String status() {
        return status;
    }

    public boolean isActive() {
        return ACTIVE_STATUS.equalsIgnoreCase(status);
    }

    public String displayLabel() {
        if (classificationCode == null) {
            return cosifCode;
        }
        return cosifCode + " - (" + classificationCode + ")";
    }

    private static String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainException(message);
        }
        return value.trim();
    }

    private static String requireNullableText(String value, String message) {
        if (value == null) {
            return null;
        }
        if (value.isBlank()) {
            throw new DomainException(message);
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductCosif productCosif)) {
            return false;
        }
        return Objects.equals(productCode, productCosif.productCode)
            && Objects.equals(cosifCode, productCosif.cosifCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productCode, cosifCode);
    }
}
