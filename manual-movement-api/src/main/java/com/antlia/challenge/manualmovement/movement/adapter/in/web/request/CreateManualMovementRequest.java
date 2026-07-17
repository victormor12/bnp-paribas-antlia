package com.antlia.challenge.manualmovement.movement.adapter.in.web.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateManualMovementRequest(
    @Min(1)
    @Max(12)
    int month,

    @Min(1)
    @Max(9999)
    int year,

    @NotBlank
    @Size(max = 4)
    String productCode,

    @NotBlank
    @Size(max = 11)
    String cosifCode,

    @NotBlank
    @Size(max = 50)
    String description,

    @NotNull
    @DecimalMin(value = "0.01")
    BigDecimal amount
) {
}
