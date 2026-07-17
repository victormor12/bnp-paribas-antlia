package com.antlia.challenge.manualmovement.product.adapter.in.web.response;

public record ProductCosifResponse(
    String productCode,
    String cosifCode,
    String classificationCode,
    String status,
    String displayLabel
) {
}
