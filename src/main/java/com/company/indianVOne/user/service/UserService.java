package com.company.indianVOne.user.service;

import com.company.indianVOne.user.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();

    User getByIdUser(Integer id);

    void deleteById(Integer id);

    User createUser(User user);
}
