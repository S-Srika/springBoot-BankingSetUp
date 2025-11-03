package com.company.indianVOne.accounts.service;

import com.company.indianVOne.accounts.entity.Accounts;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccService {
    List<Accounts> getAll();

    Accounts getById(Integer id);
}
