package com.company.indianVOne.user.dao;

import com.company.indianVOne.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDAO extends JpaRepository<User,Integer > {
}
