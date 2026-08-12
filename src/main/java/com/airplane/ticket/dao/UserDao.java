package com.airplane.ticket.dao;

import java.util.List;

import com.airplane.ticket.exception.UserAlreadyExist;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;

public interface UserDao {

    int addUser(User user) throws UserAlreadyExist;

    User getUserById(long userId) throws UserNotFound;

    User getUserByUserName(String userName) throws UserNotFound;

    User login(String userName, String password) throws UserNotFound;

    int updateUser(User user) throws UserNotFound;

    boolean deleteUserById(long userId) throws UserNotFound;

    List<User> getAllUsers();

    boolean deleteUserByUserName(String userName) throws UserNotFound;
}