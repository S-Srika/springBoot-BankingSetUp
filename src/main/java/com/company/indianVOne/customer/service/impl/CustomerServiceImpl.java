package com.company.indianVOne.customer.service.impl;


import com.company.indianVOne.customer.dao.CustomersDAO;
import com.company.indianVOne.customer.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomersDAO customersDAO;

    @Override
    public String getName() {
        return "srika";
    }

    @Override
    public List<Customer> getAll() {
        return customersDAO.findAll();
    }

    @Override
    public Customer getByIdCustomer(Long id) {
        return customersDAO.getById(id);
    }

    @Override
    public void deleteByCustomerId(Long id) {
        customersDAO.deleteById(id);
    }

    @Override
    public Customer createCustomer(Customer customer) {
        return customersDAO.save(customer);
    }

}
