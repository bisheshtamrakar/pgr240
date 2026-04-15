package com.example.dao;

import com.example.dto.UserDTO;
// import com.example.model.User;

import java.util.List;

/**
 * DAO (Data Access Object) Interface for User database operations.
 *
 * This interface defines WHAT database operations are available (save, find, update, delete)
 * but NOT HOW they are done. The actual implementation is in EmployeeDAOImpl.
 *
 * Why use an interface?
 * - The Service layer depends on this interface, not the implementation.
 *   If we ever switch from JDBC to JPA or another technology, we just write
 *   a new implementation — the Service code stays the same.
 * - Makes testing easier — we can create a fake (mock) implementation for tests.
 */
public interface UserDAO {

    // INSERT a new user into the database and return it with the generated ID
    UserDTO save(UserDTO user);

    // SELECT all users from the database
    List<UserDTO> findAll();

    // SELECT one user by their ID (returns null if not found)
    UserDTO findById(Long id);

    // UPDATE a user's information (returns null if not found)
    UserDTO update(Long id, UserDTO user);

    // DELETE a user by their ID (returns true if deleted, false if not found)
    boolean delete(Long id);

    UserDTO findByUsername(String username);
}
