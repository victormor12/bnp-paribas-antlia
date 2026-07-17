package com.antlia.challenge.manualmovement.movement.adapter.in.web.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ManualMovementResponse(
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
