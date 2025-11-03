package com.company.indianVOne.customer.dao;

import com.company.indianVOne.customer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomersDAO extends JpaRepository<Customer, Long> {
}
