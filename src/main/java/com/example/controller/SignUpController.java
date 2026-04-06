package com.example.controller;
import com.example.model.SignUp;
import com.example.model.User;
import com.example.service.UserService;
import com.example.service.LoginService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class SignUpController {

    private static final Logger logger = LoggerFactory.getLogger(SignUpController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private LoginService loginService;

    // ==================== JSP VIEW ENDPOINTS ====================

    @GetMapping("/home")
    public String index() {
        return "index";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @PostMapping("/welcome")
    public String registerAndWelcome(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {
        SignUp user = new SignUp(username, password);
        SignUp savedUser = userService.registerUser(user);
        model.addAttribute("user", savedUser);
        return "welcome";
    }

    @GetMapping("/signup")
    public String showForm(Model model) {
        model.addAttribute("user", new SignUp());
        return "signUpform";
    }

    @PostMapping("/signup")
    public String registerUser(@ModelAttribute("user") SignUp user, Model model) {
        try {
            SignUp savedUser = userService.registerUser(user);
            model.addAttribute("user", savedUser);
            return "welcome";
        } catch (Exception e) {
            logger.error("Error registering user: {}", e.getMessage(), e);
            model.addAttribute("errorMessage", e.getMessage());
            return "signUpform";
        }
    }

    @PostMapping("/userSummary")
    public String userSummary(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("contactNumber") String contactNumber,
            @RequestParam("position") String position,
            Model model) {
        User user = loginService.registerUser(name, email, contactNumber, position);
        model.addAttribute("user", user);
        return "userSummary";
    }

    // ==================== REST API ENDPOINTS ====================

    @GetMapping("/api/user-signup/all")
    @ResponseBody
    public ResponseEntity<?> getAllUsers() {
        try {
            List<SignUp> users = userService.getAllUsers();
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("count", users.size());
            response.put("users", users);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error retrieving users: {}", e.getMessage(), e);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Failed to retrieve users");
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/api/user-signup")
    @ResponseBody
    public ResponseEntity<?> registerUserApi(@RequestBody SignUp user) {
        try {
            SignUp savedUser = userService.registerUser(user);

            logger.info("User registered via API: username={}, password={}",
                    savedUser.getUsername(),
                    savedUser.getPassword());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "User registered successfully");
            response.put("user", savedUser);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Database error while registering user: {}", e.getMessage(), e);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "Failed to register user");

            return ResponseEntity.status(500).body(response);
        }
    }

    private ResponseEntity<?> buildErrorResponse(BindingResult bindingResult) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("errors", errors);
        return ResponseEntity.badRequest().body(response);
    }
}