package com.antlia.challenge.manualmovement.product.application.dto;

public record ProductCosifResult(
    String productCode,
    String cosifCode,
    String classificationCode,
    String status,
    String displayLabel
) {
}
