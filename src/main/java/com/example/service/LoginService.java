package com.example.service;

import com.example.model.User;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    public User registerUser(String name, String email, String contactNumber, String position) {
        return new User(name, email, contactNumber, position);
    }
}
