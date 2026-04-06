package com.example.service;
import com.example.model.SignUp;
import org.springframework.stereotype.Service;
import com.example.dao.UserDAO;
import com.example.dto.UserDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * The Service layer sits between the Controller and the DAO.
 *
 * Its job is to:
 * 1. Contain business logic (any rules or processing before saving/reading data)
 * 2. Convert between SignUp (used by Controller) and UserDTO (used by DAO)
 * 3. Log important events
 *
 * Why not just call the DAO directly from the Controller?
 * Separation of concerns — the Controller handles HTTP requests,
 * the Service handles business logic, and the DAO handles database access.
 */
@Service  // Tells Spring: "This is a service class — manage it as a bean"
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    // The DAO that handles database operations
    private final UserDAO userDAO;

    /**
     * Constructor — Spring automatically provides the UserDAOImpl instance.
     * This is called "dependency injection" — instead of us creating objects with "new",
     * Spring creates them and passes them where they're needed.
     */
    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Register a new user.
     * 1. Create a DTO from the given SignUp details
     * 2. Save it to the database via the DAO
     * 3. Convert the saved DTO (which now has a generated ID) back to a SignUp
     * 4. Return the SignUp to the Controller
     */
    public SignUp registerUser(SignUp user) {
        logger.info("Registering new user: username={}", user.getUsername());

        // Create a DTO to send to the database layer
        UserDTO dto = new UserDTO(user.getUsername(), user.getPassword());

        // Save to database — the DAO returns the DTO with the auto-generated ID
        UserDTO saved = userDAO.save(dto);

        logger.info("User registered successfully with id: {}", saved.getId());

        // Convert DTO back to SignUp model and return it
        return toSignUp(saved);
    }

    /**
     * Get all users from the database.
     * The DAO returns DTOs, so we convert each one to a SignUp model.
     */
    public List<SignUp> getAllUsers() {
        // Get all DTOs from the database
        List<UserDTO> dtos = userDAO.findAll();
        logger.info("Retrieved {} users from database", dtos.size());

        // Convert each DTO to a SignUp model
        List<SignUp> users = new ArrayList<>();
        for (UserDTO dto : dtos) {
            users.add(toSignUp(dto));
        }
        return users;
    }

    /**
     * Get one user by their ID.
     * Returns null if no user has that ID.
     */
    public SignUp getUserById(Long id) {
        UserDTO dto = userDAO.findById(id);

        if (dto == null) {
            logger.info("User not found with id: {}", id);
            return null;
        }

        return toSignUp(dto);
    }

    /**
     * Update an existing user's information.
     * Returns null if no user has that ID.
     */
    public SignUp updateUser(Long id, SignUp updated) {
        // Convert the SignUp model to a DTO for the database layer
        UserDTO dto = new UserDTO(
                updated.getUsername(),
                updated.getPassword()
        );

        UserDTO result = userDAO.update(id, dto);

        if (result == null) {
            logger.info("Cannot update - user not found with id: {}", id);
            return null;
        }

        return toSignUp(result);
    }

    /**
     * Delete a user by their ID.
     * Returns true if deleted, false if not found.
     */

    public boolean deleteUser(Long id) {
        boolean deleted = userDAO.delete(id);
        if (!deleted) {
            logger.info("Cannot delete - user not found with id: {}", id);
        }
        return deleted;
    }

    /**
     * Helper method: Convert a DTO (database object) to a SignUp (model object).
     * This is needed because the Controller works with SignUp objects,
     * but the DAO works with UserDTO objects.
     */
    private SignUp toSignUp(UserDTO dto) {
        SignUp user = new SignUp(dto.getUsername(), dto.getPassword());
        user.setId(dto.getId());
        return user;
    }

    
}