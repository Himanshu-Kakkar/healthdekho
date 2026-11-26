package com.healthdekho.controller;

import com.healthdekho.model.Customer;
import com.healthdekho.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class SignUpController {
    private final CustomerRepository customers;
    private final PasswordEncoder passwordEncoder;

    public SignUpController(CustomerRepository customers, PasswordEncoder passwordEncoder) {
        this.customers = customers;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/signup")
    public SignUpForm signUpForm() {
        return new SignUpForm(List.of(
                new SignUpField("name", "Full name", "text"),
                new SignUpField("username", "Username", "text"),
                new SignUpField("password", "Password", "password"),
                new SignUpField("phone", "Phone number", "tel"),
                new SignUpField("dateOfBirth", "Date of birth", "date")
        ));
    }

    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> signUp(@RequestBody SignUpRequest request) {
        if (request.username() == null || request.username().isBlank()
                || request.password() == null || request.password().isBlank()
                || request.name() == null || request.name().isBlank()
                || request.phone() == null || request.phone().isBlank()
                || request.dateOfBirth() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "All customer fields are required");
        }

        String username = request.username().trim();
        if (customers.findByUsername(username).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered");
        }

        Customer customer = new Customer(
                username,
                passwordEncoder.encode(request.password()),
                request.name().trim(),
                request.phone().trim(),
                request.dateOfBirth()
        );
        customers.saveAndFlush(customer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Account created successfully"));
    }

    public record SignUpRequest(
            String username,
            String password,
            String name,
            String phone,
            LocalDate dateOfBirth
    ) {}

    public record SignUpForm(List<SignUpField> fields) {}

    public record SignUpField(String name, String label, String type) {}
}
