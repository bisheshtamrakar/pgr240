package com.example.controller;

import com.example.model.User;
import com.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class userController {

    @Autowired
    private LoginService LoginService;

    @GetMapping("/UserSignup")
    public String showRegistrationForm() {
        return "userForm";
    }

    @PostMapping("/UserSignup")
    public String registerUser(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("position") String position,
            Model model) {

        User user = LoginService.registerUser(name, email, contactNumber, position);
        model.addAttribute("user", user);
        return "userSummary";
    }
}
