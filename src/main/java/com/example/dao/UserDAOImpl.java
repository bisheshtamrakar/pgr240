package com.example.dao;

// import com.example.dto.EmployeeDTO;
import com.example.dto.UserDTO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * This class handles all database operations for employees.
 * It uses Spring's JdbcTemplate to run SQL queries against the H2 database.
 *
 * Think of JdbcTemplate as a helper that lets you run SQL without worrying
 * about opening/closing database connections — Spring handles that for you.
 */
@Repository // Tells Spring: "This class talks to the database — manage it as a bean"
public class UserDAOImpl implements UserDAO {

    private static final Logger logger = LoggerFactory.getLogger(UserDAOImpl.class);

    // JdbcTemplate is the tool we use to run SQL queries
    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<UserDTO> rowMapper = (rs, rowNum) -> new UserDTO(
            rs.getLong("id"), // Read the "id" column as a number
            rs.getString("username"), // Read the "username" column as text
            rs.getString("password") // Read the "password" column as text
    );

    public UserDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        initTable();
    }

    private void initTable() {
        try {
            jdbcTemplate.execute(
                    "CREATE TABLE IF NOT EXISTS users (" +
                            "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                            "username VARCHAR(255) NOT NULL, " +
                            "password VARCHAR(255) NOT NULL" +
                            ")");
            logger.info("User table initialized successfully");
        } catch (Exception e) {
            logger.error("Failed to initialize user table: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public UserDTO save(UserDTO user) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            java.sql.PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            return ps;
        }, keyHolder);
        user.setId(keyHolder.getKey().longValue());
        return user;
    }

    @Override
    public List<UserDTO> findAll() {
        try {
            return jdbcTemplate.query("SELECT * FROM users", rowMapper);
        } catch (Exception e) {
            logger.error("Database error while fetching all users: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override

    public UserDTO findById(Long id) {
        try {
            List<UserDTO> results = jdbcTemplate.query(
                    "SELECT * FROM users WHERE id = ?", rowMapper, id);

            if (results.isEmpty()) {
                return null; // No user found with this ID
            }
            return results.get(0); // Return the first (and only) result
        } catch (Exception e) {
            logger.error("Database error while fetching user with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public UserDTO update(Long id, UserDTO user) {
        try {
            int rowsChanged = jdbcTemplate.update(
                    "UPDATE users SET username = ?, password = ? WHERE id = ?",
                    user.getUsername(),
                    user.getPassword(),
                    id);

            if (rowsChanged == 0) {
                return null; // No user found with this ID
            }

            user.setId(id);
            logger.info("User updated successfully with id: {}", id);
            return user;
        } catch (Exception e) {
            logger.error("Database error while updating user with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            int rowsDeleted = jdbcTemplate.update("DELETE FROM users WHERE id = ?", id);

            if (rowsDeleted > 0) {
                logger.info("User deleted successfully with id: {}", id);
                return true;
            }
            logger.info("User not found for id: {}", id);
            return false;
        } catch (Exception e) {
            logger.error("Database error while deleting user with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

}
