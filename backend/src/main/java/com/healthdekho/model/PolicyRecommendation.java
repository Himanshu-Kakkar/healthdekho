package com.healthdekho.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "policy_recommendations")
public class PolicyRecommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Customer customer;
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private InsuranceProduct product;
    @Column(nullable = false, length = 1200)
    private String recommendationReason;
    @Column(nullable = false, length = 500)
    private String suitability;
    @Column(nullable = false)
    private Instant generatedAt = Instant.now();

    protected PolicyRecommendation() {
    }

    public PolicyRecommendation(Customer customer, InsuranceProduct product, String reason, String suitability) {
        this.customer = customer;
        this.product = product;
        this.recommendationReason = reason;
        this.suitability = suitability;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public InsuranceProduct getProduct() {
        return product;
    }

    public String getRecommendationReason() {
        return recommendationReason;
    }

    public String getSuitability() {
        return suitability;
    }

    public Instant getGeneratedAt() {
        return generatedAt;
    }
}
