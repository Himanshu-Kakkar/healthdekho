package com.healthdekho.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "customer_policies", uniqueConstraints = @UniqueConstraint(columnNames = {"customer_id", "product_id"}))
public class CustomerPolicy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String policyIdentifier;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Customer customer;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private InsuranceProduct product;
    @Column(nullable = false)
    private LocalDate policyStartDate;
    @Column(nullable = false)
    private LocalDate policyMaturityDate;
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalPremiumPayable;
    @Column(nullable = false)
    private String policyStatus = "ACTIVE";

    protected CustomerPolicy() {
    }

    public CustomerPolicy(String policyIdentifier, Customer customer, InsuranceProduct product, LocalDate start, LocalDate maturity, BigDecimal total) {
        this.policyIdentifier = policyIdentifier;
        this.customer = customer;
        this.product = product;
        this.policyStartDate = start;
        this.policyMaturityDate = maturity;
        this.totalPremiumPayable = total;
    }

    public Long getId() {
        return id;
    }

    public String getPolicyIdentifier() {
        return policyIdentifier;
    }

    public Customer getCustomer() {
        return customer;
    }

    public InsuranceProduct getProduct() {
        return product;
    }

    public LocalDate getPolicyStartDate() {
        return policyStartDate;
    }

    public LocalDate getPolicyMaturityDate() {
        return policyMaturityDate;
    }

    public BigDecimal getTotalPremiumPayable() {
        return totalPremiumPayable;
    }

    public String getPolicyStatus() {
        return policyStatus;
    }
}
