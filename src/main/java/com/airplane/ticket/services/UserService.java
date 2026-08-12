package com.airplane.ticket.services;

import java.util.List;

import com.airplane.ticket.exception.UserAlreadyExist;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;

public interface UserService {

    int addUser(User user) throws UserAlreadyExist;

    int updateUser(User user) throws UserNotFound;

    boolean deleteUserByUserName(String userName) throws UserNotFound;

    User getUserByUserName(String userName) throws UserNotFound;

    List<User> getAllUsers();

    User login(String userName, String password) throws UserNotFound;
}