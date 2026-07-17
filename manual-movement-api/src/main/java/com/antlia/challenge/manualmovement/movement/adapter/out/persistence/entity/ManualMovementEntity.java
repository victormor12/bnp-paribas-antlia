package com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "MOVIMENTO_MANUAL")
public class ManualMovementEntity {

    @EmbeddedId
    private ManualMovementId id;

    @Column(name = "DES_DESCRICAO", nullable = false, length = 50)
    private String description;

    @Column(name = "DAT_MOVIMENTO", nullable = false)
    private LocalDateTime movementDate;

    @Column(name = "COD_USUARIO", nullable = false, length = 15)
    private String username;

    @Column(name = "VAL_VALOR", nullable = false, precision = 18, scale = 2)
    private BigDecimal amount;

    protected ManualMovementEntity() {
    }

    public ManualMovementEntity(
        ManualMovementId id,
        String description,
        LocalDateTime movementDate,
        String username,
        BigDecimal amount
    ) {
        this.id = id;
        this.description = description;
        this.movementDate = movementDate;
        this.username = username;
        this.amount = amount;
    }

    public ManualMovementId getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getMovementDate() {
        return movementDate;
    }

    public String getUsername() {
        return username;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
