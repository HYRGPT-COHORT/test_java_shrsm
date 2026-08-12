package com.airplane.ticket.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class User {

    @Min(value = 1, message = "User ID must be positive.")
    private long userId;

    @NotBlank(message = "Username is required.")
    @Size(max = 50, message = "Username cannot exceed 50 characters.")
    private String userName;

    @NotBlank(message = "Password is required.")
    @Size(max = 255, message = "Password cannot exceed 255 characters.")
    private String password;

    @NotBlank(message = "Role is required.")
    @Size(max = 50, message = "Role cannot exceed 50 characters.")
    private String role;

    public User() {
    }

    public User(long userId, String userName, String password, String role) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}