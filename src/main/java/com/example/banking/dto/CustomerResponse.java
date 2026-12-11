package com.example.banking.dto;

import com.example.banking.entity.Customer;

public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phone
) {
    public static CustomerResponse toCustomerEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullname(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}