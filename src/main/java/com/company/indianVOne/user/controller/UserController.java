package com.company.indianVOne.user.controller;


import com.company.indianVOne.user.entity.User;
import com.company.indianVOne.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/all-user")
    public List<User> getAllUsers(){
        return userService.getAllUsers() ;
    }

    @GetMapping("/all-user/{id}")
    public User getById(@PathVariable  Integer id){
        return userService.getByIdUser(id);
    }

    @DeleteMapping("/all-user/{id}")
    public String deleteById(@PathVariable Integer id){
        userService.deleteById(id);
        return "Success";
    }

    @PostMapping("/all-user/create")
    public User createUser(@RequestBody  User user){
        return userService.createUser(user);
    }
}
