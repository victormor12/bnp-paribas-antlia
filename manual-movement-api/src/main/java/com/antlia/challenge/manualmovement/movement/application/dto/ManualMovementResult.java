package com.antlia.challenge.manualmovement.movement.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ManualMovementResult(
    int month,
    int year,
    long launchNumber,
    String productCode,
    String cosifCode,
    String description,
    LocalDateTime movementDate,
    String username,
    BigDecimal amount
) {
}
