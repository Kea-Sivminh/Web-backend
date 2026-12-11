package com.example.banking.service;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.entity.Customer;
import com.example.banking.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerResponse saveCustomer(CustomerRequest customerRequest) {
       /* if (customerRepository.existsByEmail(customerRequest.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already exists: " + customerRequest.email());
        }*/
        Customer customer = new Customer();
        customer.setFullname(customerRequest.fullName());
        customer.setEmail(customerRequest.email());
        customer.setPhone(customerRequest.phone());
        return CustomerResponse.toCustomerEntity(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::toCustomerEntity)
                .toList();
    }

    public CustomerResponse getCustomerById(Long id) {
        return CustomerResponse.toCustomerEntity(findCustomerOrThrow(id));
    }
    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {
        Customer existingCustomer = findCustomerOrThrow(id);
        existingCustomer.setFullname(customerRequest.fullName());
        existingCustomer.setEmail(customerRequest.email());
        existingCustomer.setPhone(customerRequest.phone());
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