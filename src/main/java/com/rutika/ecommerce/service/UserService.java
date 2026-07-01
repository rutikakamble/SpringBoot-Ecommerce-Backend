package com.rutika.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.rutika.ecommerce.entity.User;
import com.rutika.ecommerce.exception.UserAlreadyExistsException;
import com.rutika.ecommerce.repository.UserRepository;
import com.rutika.ecommerce.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.rutika.ecommerce.dto.UserDTO;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService;

    public UserDTO saveUser(User user) {

        if (repository.findByEmail(user.getEmail()).isPresent()) {

            throw new UserAlreadyExistsException("Email already exists");
        }
        
        if (user.getRole() == null || user.getRole().isBlank()) {

            user.setRole("USER");
        }


        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        User savedUser = repository.save(user);

        UserDTO dto = new UserDTO();

        dto.setId(savedUser.getId());
        dto.setName(savedUser.getName());
        dto.setEmail(savedUser.getEmail());
        
        dto.setRole(savedUser.getRole());

        return dto;
    }
    
    public String loginUser(String email, String password) {

        System.out.println("🔥 LOGIN SERVICE HIT");

        User user = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("USER FOUND: " + user.getEmail());

        if (passwordEncoder.matches(password, user.getPassword())) {

        	String token = jwtService.generateToken(
        	        user.getEmail(),
        	        user.getRole()
        	);
            System.out.println("TOKEN GENERATED: " + token);

            return token;
        }

        return "Invalid Password";
    }
 }