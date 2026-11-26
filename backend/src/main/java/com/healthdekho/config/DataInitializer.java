package com.healthdekho.config;

import com.healthdekho.model.*;
import com.healthdekho.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seed(
            CustomerRepository customers,
            InsuranceProductRepository products,
            PasswordEncoder encoder,
            @Value("${app.seed.username:}") String seedUsername,
            @Value("${app.seed.password:}") String seedPassword) {
        return args -> {
            if (seedUsername.isBlank() || seedPassword.isBlank()) return;

            Customer customer = customers.findByUsername(seedUsername).orElse(null);
            if (customer == null || !encoder.matches(seedPassword, customer.getPassword())) return;

            if (products.count() == 0) products.saveAll(List.of(
                    new InsuranceProduct("HLT-1001", "Health Secure Plus", "Health", 1, new BigDecimal("1000000"), "Monthly", new BigDecimal("1250"), 18, 65),
                    new InsuranceProduct("HLT-1002", "Family Health Shield", "Health", 1, new BigDecimal("2500000"), "Yearly", new BigDecimal("14800"), 18, 60),
                    new InsuranceProduct("LIF-2001", "Term Life Advantage", "Life", 20, new BigDecimal("5000000"), "Yearly", new BigDecimal("9800"), 18, 55),
                    new InsuranceProduct("LIF-2002", "Life Goal Builder", "Life", 15, new BigDecimal("3000000"), "Half-Yearly", new BigDecimal("7200"), 18, 60),
                    new InsuranceProduct("ACC-3001", "Personal Accident Care", "Accident", 5, new BigDecimal("1500000"), "Quarterly", new BigDecimal("950"), 18, 65),
                    new InsuranceProduct("CRIT-4001", "Critical Care Cover", "Critical Illness", 10, new BigDecimal("2000000"), "Yearly", new BigDecimal("5600"), 21, 60)
            ));
        };
    }
}
