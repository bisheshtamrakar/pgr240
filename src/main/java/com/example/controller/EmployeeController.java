package com.example.controller;

import com.example.model.User;
import com.example.service.LoginService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private LoginService loginService;

    // Show the registration form
    @GetMapping("/register")
    public String showRegisterForm() {
        return "employeeForm"; // employeeForm.jsp
    }

    // Show summary page — reads query params and puts them in model
    @GetMapping("/register/Summary")
    public String showSummary(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("position") String position,
            Model model) {

        User user = new User(name, email, contactNumber, position);
        model.addAttribute("employee", user);
        return "employeeSummary"; // employeeSummary.jsp
    }

    // REST API — receives JSON, saves user, returns JSON response
    @PostMapping("/api/register")
    @ResponseBody
    public ResponseEntity<?> registerEmployee(@RequestBody User user) {
        try {
            // Validate fields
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

            // Save via service
            User savedUser = loginService.registerUser(
                    user.getName(),
                    user.getEmail(),
                    user.getContactNumber(),
                    user.getPosition()
            );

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