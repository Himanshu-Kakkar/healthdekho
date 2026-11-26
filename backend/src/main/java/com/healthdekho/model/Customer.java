package com.healthdekho.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private String contactInformation;
    @Column(nullable = false)
    private LocalDate dateOfBirth;

    protected Customer() {
    }

    public Customer(String username, String password, String customerName, String contactInformation, LocalDate dateOfBirth) {
        this.username = username;
        this.password = password;
        this.customerName = customerName;
        this.contactInformation = contactInformation;
        this.dateOfBirth = dateOfBirth;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getContactInformation() {
        return contactInformation;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
}
