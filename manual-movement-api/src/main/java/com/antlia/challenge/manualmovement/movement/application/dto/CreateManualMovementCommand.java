package com.antlia.challenge.manualmovement.movement.application.dto;

import java.math.BigDecimal;

public record CreateManualMovementCommand(
    int month,
    int year,
    String productCode,
    String cosifCode,
    String description,
    BigDecimal amount
) {
}
