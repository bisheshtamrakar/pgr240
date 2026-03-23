package com.example.controller;

import com.example.model.SignUp;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SignUpController {

    @Autowired
    private UserService userService;

    // Show form
    @GetMapping("/signup")
    public String showForm(Model model) {
        model.addAttribute("user", new SignUp());
        return "signUpform";
    }

    // Handle form submit
    @PostMapping("/signup")
    public String registerUser(@ModelAttribute("user") SignUp user, Model model) {

        SignUp savedUser = userService.registerUser(user);
        model.addAttribute("user", savedUser);

        return "welcome";
    }
}