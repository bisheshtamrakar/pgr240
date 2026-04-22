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
import java.util.regex.Pattern;

@Controller
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\d{10}$");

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
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("position") String position,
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
            // Validate fields
            Map<String, String> errors = new HashMap<>();

            if (user.getName() == null || user.getName().trim().isEmpty()) {
                errors.put("name", "Name is required");
            }

            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                errors.put("email", "Email is required");
            } else if (!EMAIL_PATTERN.matcher(user.getEmail().trim()).matches()) {
                errors.put("email", "Email is invalid");
            }

            if (user.getContactNumber() == null || user.getContactNumber().trim().isEmpty()) {
                errors.put("contactNumber", "Contact number is required");
            } else if (!PHONE_PATTERN.matcher(user.getContactNumber().trim()).matches()) {
                errors.put("contactNumber", "Contact number must be 10 digits");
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

            // Save to DB via UserService so we get a real generated ID back
            SignUp signUp = new SignUp();
            signUp.setUsername(user.getName());
            signUp.setPassword("employee"); // placeholder password for employee records
            SignUp savedSignUp = userService.registerUser(signUp);

            // Build response User with the saved ID
            User savedUser = new User(
                    user.getName(),
                    user.getEmail(),
                    user.getContactNumber(),
                    user.getPosition()
            );
            savedUser.setId(savedSignUp.getId());

            session.setAttribute("user", savedUser);
            logger.info("Employee registered: {} with id: {}", savedUser.getName(), savedUser.getId());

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

    @DeleteMapping("/api/employees/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            boolean deleted = userService.deleteUser(id);
            if (!deleted) {
                Map<String, Object> response = new HashMap<>();
                response.put("status", "error");
                response.put("message", "Employee not found");
                return ResponseEntity.status(404).body(response);
            }
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Employee deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error deleting employee: {}", e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Unexpected error occurred");
            return ResponseEntity.status(500).body(response);
        }
    }
}