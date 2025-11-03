package com.company.indianVOne.accounts.controller;

import com.company.indianVOne.accounts.entity.Accounts;
import com.company.indianVOne.accounts.service.AccService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/account")

public class AccController {
    @Autowired
    private AccService accService;

    @GetMapping("/all-acc")
    public List<Accounts> getAll(){
        return accService.getAll();
    }

    @GetMapping("/{id}")
    public Accounts getById(@PathVariable  Integer id){
        return accService.getById(id);
    }
}
