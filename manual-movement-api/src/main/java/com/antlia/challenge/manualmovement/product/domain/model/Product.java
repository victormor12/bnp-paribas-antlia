package com.antlia.challenge.manualmovement.product.domain.model;

import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;

import java.util.Objects;

public final class Product {

    private static final String ACTIVE_STATUS = "A";

    private final String code;
    private final String description;
    private final String status;

    public Product(String code, String description, String status) {
        this.code = requireText(code, "Product code is required");
        this.description = requireNullableText(description, "Product description must not be blank");
        this.status = requireNullableText(status, "Product status must not be blank");
    }

    public String code() {
        return code;
    }

    public String description() {
        return description;
    }

    public String status() {
        return status;
    }

    public boolean isActive() {
        return ACTIVE_STATUS.equalsIgnoreCase(status);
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
        if (!(other instanceof Product product)) {
            return false;
        }
        return Objects.equals(code, product.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
