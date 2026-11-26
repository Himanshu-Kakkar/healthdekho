package com.healthdekho.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "insurance_products")
public class InsuranceProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String productCode;
    @Column(nullable = false)
    private String policyName;
    @Column(nullable = false)
    private String policyType;
    @Column(nullable = false)
    private int policyTerm;
    @Column(nullable = false)
    private BigDecimal sumInsured;
    @Column(nullable = false)
    private String premiumFrequency;
    @Column(nullable = false)
    private BigDecimal premiumAmount;
    @Column(nullable = false)
    private int minimumEntryAge;
    @Column(nullable = false)
    private int maximumEntryAge;
    @Column(nullable = false)
    private boolean active = true;

    protected InsuranceProduct() {
    }

    public InsuranceProduct(String productCode, String policyName, String policyType, int policyTerm, BigDecimal sumInsured, String premiumFrequency, BigDecimal premiumAmount, int minimumEntryAge, int maximumEntryAge) {
        this.productCode = productCode;
        this.policyName = policyName;
        this.policyType = policyType;
        this.policyTerm = policyTerm;
        this.sumInsured = sumInsured;
        this.premiumFrequency = premiumFrequency;
        this.premiumAmount = premiumAmount;
        this.minimumEntryAge = minimumEntryAge;
        this.maximumEntryAge = maximumEntryAge;
    }

    public Long getId() {
        return id;
    }

    public String getProductCode() {
        return productCode;
    }

    public String getPolicyName() {
        return policyName;
    }

    public String getPolicyType() {
        return policyType;
    }

    public int getPolicyTerm() {
        return policyTerm;
    }

    public BigDecimal getSumInsured() {
        return sumInsured;
    }

    public String getPremiumFrequency() {
        return premiumFrequency;
    }

    public BigDecimal getPremiumAmount() {
        return premiumAmount;
    }

    public int getMinimumEntryAge() {
        return minimumEntryAge;
    }

    public int getMaximumEntryAge() {
        return maximumEntryAge;
    }

    public boolean isActive() {
        return active;
    }
}
