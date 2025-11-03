package com.company.indianVOne.accounts.service;

import com.company.indianVOne.accounts.dao.AccDAO;
import com.company.indianVOne.accounts.entity.Accounts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AccServiceImpl implements AccService{
    @Autowired
    private AccDAO accDAO;

    @Override
    public List<Accounts> getAll(){
        return accDAO.findAll();
    }

    @Override
    public Accounts getById(Integer id) {
        return accDAO.findById(id);
    }

}
