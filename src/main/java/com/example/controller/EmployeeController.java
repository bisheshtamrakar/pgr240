package com.example.controller;

import com.example.model.SignUp;
import com.example.model.User;
import com.example.service.LoginService;
import com.example.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private LoginService loginService;

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegisterForm() {
        return "employeeForm";
    }

    @GetMapping("/register/Summary")
    public String showSummary(
            @RequestParam("name") String name,                      // ✅ explicit name
            @RequestParam("email") String email,                    // ✅ explicit name
            @RequestParam("contactNumber") String contactNumber,    // ✅ explicit name
            @RequestParam("position") String position,              // ✅ explicit name
            Model model) {

        User user = new User(name, email, contactNumber, position);
        model.addAttribute("employee", user);
        return "employeeSummary";
    }

    @GetMapping("/api/employees")
    @ResponseBody
    public ResponseEntity<?> getAllEmployees() {
        List<SignUp> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/api/register")
    @ResponseBody
    public ResponseEntity<?> registerEmployee(@RequestBody User user, HttpSession session) {
        try {
            Map<String, String> errors = new HashMap<>();

            if (user.getName() == null || user.getName().trim().isEmpty()) {
                errors.put("name", "Name is required");
            }
            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                errors.put("email", "Email is required");
            }
            if (user.getContactNumber() == null || user.getContactNumber().trim().isEmpty()) {
                errors.put("contactNumber", "Contact number is required");
            }
            if (user.getPosition() == null || user.getPosition().trim().isEmpty()) {
                errors.put("position", "Position is required");
            }

            if (!errors.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "error");
                response.put("errors", errors);
                return ResponseEntity.badRequest().body(response);
            }

            User savedUser = loginService.registerUser(
                    user.getName(),
                    user.getEmail(),
                    user.getContactNumber(),
                    user.getPosition());

            session.setAttribute("user", savedUser);
            logger.info("Employee registered: {}", savedUser.getName());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("employee", savedUser);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error registering employee: {}", e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Unexpected error occurred");
            return ResponseEntity.status(500).body(response);
        }
    }
}