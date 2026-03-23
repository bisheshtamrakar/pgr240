package com.example.service;

import com.example.model.SignUp;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public SignUp registerUser(SignUp user) {
        return user;
    }
}