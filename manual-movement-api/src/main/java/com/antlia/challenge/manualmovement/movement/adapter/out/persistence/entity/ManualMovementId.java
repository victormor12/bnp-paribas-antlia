package com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ManualMovementId implements Serializable {

    @Column(name = "DAT_MES", nullable = false, precision = 2, scale = 0)
    private Integer month;

    @Column(name = "DAT_ANO", nullable = false, precision = 4, scale = 0)
    private Integer year;

    @Column(name = "NUM_LANCAMENTO", nullable = false, precision = 18, scale = 0)
    private Long launchNumber;

    @Column(name = "COD_PRODUTO", nullable = false, length = 4)
    private String productCode;

    @Column(name = "COD_COSIF", nullable = false, length = 11)
    private String cosifCode;

    protected ManualMovementId() {
    }

    public ManualMovementId(Integer month, Integer year, Long launchNumber, String productCode, String cosifCode) {
        this.month = month;
        this.year = year;
        this.launchNumber = launchNumber;
        this.productCode = productCode;
        this.cosifCode = cosifCode;
    }

    public Integer getMonth() {
        return month;
    }

    public Integer getYear() {
        return year;
    }

    public Long getLaunchNumber() {
        return launchNumber;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getCosifCode() {
        return cosifCode;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualMovementId that)) {
            return false;
        }
        return Objects.equals(month, that.month)
            && Objects.equals(year, that.year)
            && Objects.equals(launchNumber, that.launchNumber)
            && Objects.equals(productCode, that.productCode)
            && Objects.equals(cosifCode, that.cosifCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(month, year, launchNumber, productCode, cosifCode);
    }
}
