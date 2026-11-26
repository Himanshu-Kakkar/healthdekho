package com.healthdekho.security;

import com.healthdekho.repository.CustomerRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
    private final CustomerRepository customers;

    public CustomerUserDetailsService(CustomerRepository customers) {
        this.customers = customers;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        var customer = customers.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Customer was not found"));
        return User.withUsername(customer.getUsername()).password(customer.getPassword()).roles("CUSTOMER").build();
    }
}
