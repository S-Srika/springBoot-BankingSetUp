package com.company.indianVOne.customer.service.impl;

import com.company.indianVOne.customer.entity.Customer;

import java.util.List;

public interface CustomerService {

    String getName();

    List<Customer> getAll();
    Customer getByIdCustomer(Long id);

    void deleteByCustomerId(Long id);

    Customer createCustomer(Customer customer);
}
