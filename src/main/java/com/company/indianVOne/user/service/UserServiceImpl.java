package com.company.indianVOne.user.service;

import com.company.indianVOne.user.dao.UserDAO;
import com.company.indianVOne.user.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserDAO userDAO;
    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    @Override
    public User getByIdUser(Integer id) {
        return userDAO.getById(id);
    }

    @Override
    public void deleteById(Integer id) {
        userDAO.deleteById(id);
    }

    @Override
    public User createUser(User user) {
        return userDAO.save(user);
    }
}
