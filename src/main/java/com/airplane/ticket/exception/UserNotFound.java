package com.airplane.ticket.exception;

public class UserNotFound extends Exception {

    private static final long serialVersionUID = 1L;

    private final String username;

    public UserNotFound(String message) {
        this(message, null);
    }

    public UserNotFound(String message, String username) {
        super(message);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}