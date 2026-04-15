package com.example.controller;

import com.example.model.User;
import com.example.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class userController {

    @Autowired
    private LoginService loginService;

    @GetMapping("/UserSignup")
    public String showRegistrationForm() {
        return "userForm";
    }

    @PostMapping("/UserSignup")
    public String registerUser(
            @RequestParam("name") String name,                      // ✅ explicit name
            @RequestParam("email") String email,                    // ✅ explicit name
            @RequestParam("contactNumber") String contactNumber,    // ✅ explicit name
            @RequestParam("position") String position,              // ✅ explicit name
            Model model) {
        User user = loginService.registerUser(name, email, contactNumber, position);
        model.addAttribute("user", user);
        return "userSummary";
    }
}

@RestController
@RequestMapping("/api/users")
class UserApiController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public User registerUser(@RequestBody User user) {
        return loginService.registerUser(
                user.getName(),
                user.getEmail(),
                user.getContactNumber(),
                user.getPosition()
        );
    }
}