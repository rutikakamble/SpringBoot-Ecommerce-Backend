package com.rutika.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rutika.ecommerce.entity.User;
import com.rutika.ecommerce.service.UserService;
import com.rutika.ecommerce.dto.UserDTO;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public UserDTO registerUser(@RequestBody User user) {

        return service.saveUser(user);
    }
    
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        return service.loginUser(
                user.getEmail(),
                user.getPassword()
        );
    }

}