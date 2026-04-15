package com.example.model;

public class User {

    private String name;
    private String email;
    private String contactNumber;
    private String position;
    private String username;
    private String password;

    public User() {}

    // ✅ Original 4-arg constructor — needed by LoginService and EmployeeController
    public User(String name, String email, String contactNumber, String position) {
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.position = position;
    }

    // ✅ 6-arg constructor — needed if creating user with username/password too
    public User(String name, String email, String contactNumber, String position, String username, String password) {
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.position = position;
        this.username = username;
        this.password = password;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}