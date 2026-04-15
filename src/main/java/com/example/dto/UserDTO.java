package com.example.dto;

/**
 * DTO (Data Transfer Object) — a simple container for passing employee data
 * between the Service layer and the DAO (database) layer.
 *
 * Why not just use the Employee model everywhere?
 * The Employee model has validation annotations (@NotBlank, @Email, etc.)
 * that are only needed in the Controller layer. The database layer doesn't
 * care about validation — it just needs the raw data. The DTO keeps these
 * concerns separate.
 *
 * Think of it like this:
 * - Employee = what the user sees (with input validation)
 * - EmployeeDTO = what the database sees (just plain data)
 */
public class UserDTO {

    private String username;
    private String password;
    private Long id;

    // No-argument constructor
    public UserDTO() {
    }

    // Constructor without id (used when creating a NEW employee — id doesn't exist yet)
    public UserDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Constructor with id (used when reading an EXISTING employee from the database)
    public UserDTO(Long id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserDTO{id=" + id + ", username='" + username + "', password='" + password + "'}";
    }
}
