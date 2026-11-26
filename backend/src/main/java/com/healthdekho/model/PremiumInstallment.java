package com.healthdekho.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "premium_installments")
public class PremiumInstallment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private CustomerPolicy customerPolicy;
    @Column(nullable = false)
    private int installmentNumber;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal premiumAmount;
    @Column(nullable = false)
    private String paymentStatus = "PENDING";
    private LocalDate paidDate;

    protected PremiumInstallment() {
    }

    public PremiumInstallment(CustomerPolicy policy, int number, LocalDate due, BigDecimal amount) {
        customerPolicy = policy;
        installmentNumber = number;
        dueDate = due;
        premiumAmount = amount;
    }

    public Long getId() {
        return id;
    }

    public CustomerPolicy getCustomerPolicy() {
        return customerPolicy;
    }

    public int getInstallmentNumber() {
        return installmentNumber;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public BigDecimal getPremiumAmount() {
        return premiumAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public LocalDate getPaidDate() {
        return paidDate;
    }

    public void markPaid(LocalDate date) {
        paymentStatus = "PAID";
        paidDate = date;
    }
}
