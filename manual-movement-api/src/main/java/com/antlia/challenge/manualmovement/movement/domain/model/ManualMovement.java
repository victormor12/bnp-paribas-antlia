package com.antlia.challenge.manualmovement.movement.domain.model;

import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public final class ManualMovement {

    private final int month;
    private final int year;
    private final long launchNumber;
    private final String productCode;
    private final String cosifCode;
    private final String description;
    private final LocalDateTime movementDate;
    private final String username;
    private final BigDecimal amount;

    public ManualMovement(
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
        validateMonth(month);
        validateYear(year);
        validateLaunchNumber(launchNumber);
        this.productCode = requireText(productCode, "Product code is required");
        this.cosifCode = requireText(cosifCode, "Cosif code is required");
        this.description = requireText(description, "Description is required");
        this.movementDate = Objects.requireNonNull(movementDate, "Movement date is required");
        this.username = requireText(username, "Username is required");
        this.amount = validateAmount(amount);
        this.month = month;
        this.year = year;
        this.launchNumber = launchNumber;
    }

    public int month() {
        return month;
    }

    public int year() {
        return year;
    }

    public long launchNumber() {
        return launchNumber;
    }

    public String productCode() {
        return productCode;
    }

    public String cosifCode() {
        return cosifCode;
    }

    public String description() {
        return description;
    }

    public LocalDateTime movementDate() {
        return movementDate;
    }

    public String username() {
        return username;
    }

    public BigDecimal amount() {
        return amount;
    }

    private static void validateMonth(int month) {
        if (month < 1 || month > 12) {
            throw new DomainException("Month must be between 1 and 12");
        }
    }

    private static void validateYear(int year) {
        if (year < 1) {
            throw new DomainException("Year must be greater than zero");
        }
    }

    private static void validateLaunchNumber(long launchNumber) {
        if (launchNumber < 1) {
            throw new DomainException("Launch number must be greater than zero");
        }
    }

    private static BigDecimal validateAmount(BigDecimal amount) {
        if (amount == null) {
            throw new DomainException("Amount is required");
        }
        if (amount.signum() <= 0) {
            throw new DomainException("Amount must be greater than zero");
        }
        return amount;
    }

    private static String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainException(message);
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualMovement manualMovement)) {
            return false;
        }
        return month == manualMovement.month
            && year == manualMovement.year
            && launchNumber == manualMovement.launchNumber
            && Objects.equals(productCode, manualMovement.productCode)
            && Objects.equals(cosifCode, manualMovement.cosifCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(month, year, launchNumber, productCode, cosifCode);
    }
}
