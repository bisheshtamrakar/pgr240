package com.example.controller;

import com.example.security.JwtUtil;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Handles login page and form submission.
 * After successful login, redirects to /dashboard where user picks Employee or Product.
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/login")
    public String showLoginPage() {
        return "hello";
    }

    @PostMapping("/login")
    public String handleLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        boolean valid = userService.authenticate(username, password);
        if (valid) {
            String token = jwtUtil.generateToken(username);
            session.setAttribute("jwtToken", token);
            session.setAttribute("loggedInUser", username);
            return "redirect:/dashboard";  // Go to dashboard instead of /register
        }

        model.addAttribute("error", "Invalid username or password");
        return "hello";
    }
}