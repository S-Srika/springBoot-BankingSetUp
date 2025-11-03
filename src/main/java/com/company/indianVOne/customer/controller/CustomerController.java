package com.company.indianVOne.customer.controller;

import com.company.indianVOne.customer.entity.Customer;
import com.company.indianVOne.customer.service.impl.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/test")
    public String test(){
        return "srika";
    }


    @GetMapping("/cus")
    public List<Customer> getAll(){
        return customerService.getAll();
    }

    @GetMapping("/cus/{id}")
    public Customer getById(@PathVariable Long id){
        return customerService.getByIdCustomer(id);
    }
    @DeleteMapping("/cus/{id}")
    public String delete(@PathVariable Long id){
        customerService.deleteByCustomerId(id);
        return "Success";
    }
    @PostMapping("/cus/create")
    public Customer createCustomer(@RequestBody Customer customer){
        return customerService.createCustomer(customer);
    }


}
