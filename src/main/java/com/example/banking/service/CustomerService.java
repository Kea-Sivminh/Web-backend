package com.example.banking.service;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.entity.Customer;
import com.example.banking.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse saveCustomer(CustomerRequest customerRequest) {
        String normalizedEmail = customerRequest.email().trim().toLowerCase();
        if (customerRepository.existsByEmail(normalizedEmail)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists: " + normalizedEmail);
        }

        Customer customer = new Customer();
        customer.setFullname(customerRequest.fullName().trim());
        customer.setEmail(normalizedEmail);
        customer.setPhone(customerRequest.phone().trim());

        return CustomerResponse.toCustomerEntity(customerRepository.save(customer));
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::toCustomerEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public CustomerResponse getCustomerById(Long id) {
        return CustomerResponse.toCustomerEntity(findCustomerOrThrow(id));
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {
        Customer existingCustomer = findCustomerOrThrow(id);
        String normalizedEmail = customerRequest.email().trim().toLowerCase();

        customerRepository.findByEmail(normalizedEmail)
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT, "Email already exists: " + normalizedEmail);
                });

        existingCustomer.setFullname(customerRequest.fullName().trim());
        existingCustomer.setEmail(normalizedEmail);
        existingCustomer.setPhone(customerRequest.phone().trim());

        return CustomerResponse.toCustomerEntity(customerRepository.save(existingCustomer));
    }

    public String deleteCustomer(Long id) {
        Customer existingCustomer = findCustomerOrThrow(id);
        customerRepository.delete(existingCustomer);
        return "Deleted success";
    }

    private Customer findCustomerOrThrow(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found with id: " + id));
    }
}