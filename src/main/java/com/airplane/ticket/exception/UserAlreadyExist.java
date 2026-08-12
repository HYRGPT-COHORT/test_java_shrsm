package com.airplane.ticket.exception;

import com.airplane.ticket.model.User;

public class UserAlreadyExist extends Exception {

    private static final long serialVersionUID = 1L;

    private final User user;

    public UserAlreadyExist(String message) {
        this(message, null);
    }

    public UserAlreadyExist(String message, User user) {
        super(message);
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}