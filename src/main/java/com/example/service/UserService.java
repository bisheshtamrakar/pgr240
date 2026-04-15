package com.example.service;

import com.example.model.SignUp;
import org.springframework.stereotype.Service;
import com.example.dao.UserDAO;
import com.example.dto.UserDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserDAO userDAO;

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    // ✅ Returns boolean — matches AuthController
    public boolean authenticate(String username, String password) {
        UserDTO dto = userDAO.findByUsername(username);
        return dto != null && dto.getPassword().equals(password);
    }

    public SignUp registerUser(SignUp user) {
        logger.info("Registering new user: username={}", user.getUsername());
        UserDTO dto = new UserDTO(user.getUsername(), user.getPassword());
        UserDTO saved = userDAO.save(dto);
        logger.info("User registered successfully with id: {}", saved.getId());
        return toSignUp(saved);
    }

    public List<SignUp> getAllUsers() {
        List<UserDTO> dtos = userDAO.findAll();
        logger.info("Retrieved {} users from database", dtos.size());
        List<SignUp> users = new ArrayList<>();
        for (UserDTO dto : dtos) {
            users.add(toSignUp(dto));
        }
        return users;
    }

    public SignUp getUserById(Long id) {
        UserDTO dto = userDAO.findById(id);
        if (dto == null) {
            logger.info("User not found with id: {}", id);
            return null;
        }
        return toSignUp(dto);
    }

    public SignUp updateUser(Long id, SignUp updated) {
        UserDTO dto = new UserDTO(updated.getUsername(), updated.getPassword());
        UserDTO result = userDAO.update(id, dto);
        if (result == null) {
            logger.info("Cannot update - user not found with id: {}", id);
            return null;
        }
        return toSignUp(result);
    }

    public boolean deleteUser(Long id) {
        boolean deleted = userDAO.delete(id);
        if (!deleted) {
            logger.info("Cannot delete - user not found with id: {}", id);
        }
        return deleted;
    }

    private SignUp toSignUp(UserDTO dto) {
        SignUp user = new SignUp(dto.getUsername(), dto.getPassword());
        user.setId(dto.getId());
        return user;
    }
}