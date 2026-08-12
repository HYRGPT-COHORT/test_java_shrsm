package com.airplane.ticket.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airplane.ticket.dao.UserDao;
import com.airplane.ticket.exception.UserAlreadyExist;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    @Autowired
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public int addUser(User user) throws UserAlreadyExist {
        return userDao.addUser(user);
    }

    @Override
    public int updateUser(User user) throws UserNotFound {
        return userDao.updateUser(user);
    }

    @Override
    public boolean deleteUserByUserName(String userName) throws UserNotFound {
        return userDao.deleteUserByUserName(userName);
    }

    @Override
    public User getUserByUserName(String userName) throws UserNotFound {
        return userDao.getUserByUserName(userName);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    public User login(String userName, String password) throws UserNotFound {
        return userDao.login(userName, password);
    }


}