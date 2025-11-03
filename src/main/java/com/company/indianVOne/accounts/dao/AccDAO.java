package com.company.indianVOne.accounts.dao;

import com.company.indianVOne.accounts.entity.Accounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccDAO extends JpaRepository<Accounts ,Long> {
    Accounts findById(Integer id);
}
