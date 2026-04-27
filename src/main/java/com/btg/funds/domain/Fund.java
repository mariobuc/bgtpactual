package com.btg.funds.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "funds")
public class Fund extends AuditableEntity {

    @Column(nullable = false, unique = true, length = 80)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "minimum_amount", nullable = false, precision = 19, scale = 0)
    private BigDecimal minimumAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FundCategory category;

    protected Fund() {
    }

    public Fund(String code, String name, BigDecimal minimumAmount, FundCategory category) {
        this.code = code;
        this.name = name;
        this.minimumAmount = minimumAmount;
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMinimumAmount() {
        return minimumAmount;
    }

    public FundCategory getCategory() {
        return category;
    }
}
