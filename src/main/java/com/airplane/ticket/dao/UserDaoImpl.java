package com.airplane.ticket.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.airplane.ticket.exception.UserAlreadyExist;
import com.airplane.ticket.exception.UserNotFound;
import com.airplane.ticket.model.User;
import com.airplane.ticket.util.AirplaneQueryMapper;

@Repository
public class UserDaoImpl implements UserDao {

    private final JdbcTemplate template;

    private final RowMapper<User> rowMapper = (rs, rowNumber) -> {
        User user = new User();

        user.setUserId(rs.getLong("user_id"));
        user.setUserName(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setRole(rs.getString("role"));

        return user;
    };

    public UserDaoImpl(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public int addUser(User user) throws UserAlreadyExist {
        Integer existingCount = template.queryForObject(
                AirplaneQueryMapper.SELECT_USER_COUNT_BY_USERNAME_QUERY,
                Integer.class,
                user.getUserName()
        );

        if (existingCount != null && existingCount > 0) {
            throw new UserAlreadyExist(
                    "User with username " + user.getUserName()
                            + " already exists."
            );
        }

        return template.update(
                AirplaneQueryMapper.INSERT_USER_QUERY,
                user.getUserName(),
                user.getPassword(),
                user.getRole()
        );
    }

    @Override
    public User getUserById(long userId) throws UserNotFound {
        List<User> users = template.query(
                AirplaneQueryMapper.SELECT_USER_BY_ID_QUERY,
                rowMapper,
                userId
        );

        if (users.isEmpty()) {
            throw new UserNotFound(
                    "User with ID " + userId + " not found."
            );
        }

        return users.get(0);
    }

    @Override
    public User getUserByUserName(String userName)
            throws UserNotFound {

        List<User> users = template.query(
                AirplaneQueryMapper.SELECT_USER_BY_USERNAME_QUERY,
                rowMapper,
                userName
        );

        if (users.isEmpty()) {
            throw new UserNotFound(
                    "User with username " + userName + " not found."
            );
        }

        return users.get(0);
    }

    @Override
    public User login(String userName, String password)
            throws UserNotFound {

        List<User> users = template.query(
                AirplaneQueryMapper.LOGIN_QUERY,
                rowMapper,
                userName,
                password
        );

        if (users.isEmpty()) {
            throw new UserNotFound(
                    "Invalid username or password."
            );
        }

        return users.get(0);
    }

    @Override
    public int updateUser(User user) throws UserNotFound {
        int rowsCount = template.update(
                AirplaneQueryMapper.UPDATE_USER_QUERY,
                user.getUserName(),
                user.getPassword(),
                user.getRole(),
                user.getUserId()
        );

        if (rowsCount == 0) {
            throw new UserNotFound(
                    "User with ID " + user.getUserId() + " not found."
            );
        }

        return rowsCount;
    }

    @Override
    public boolean deleteUserById(long userId)
            throws UserNotFound {

        int rowsCount = template.update(
                AirplaneQueryMapper.DELETE_USER_QUERY,
                userId
        );

        if (rowsCount == 0) {
            throw new UserNotFound(
                    "User with ID " + userId + " not found."
            );
        }

        return true;
    }

    @Override
    public List<User> getAllUsers() {
        return template.query(
                AirplaneQueryMapper.SELECT_ALL_USERS_QUERY,
                rowMapper
        );
    }

    @Override
    public boolean deleteUserByUserName(String userName)
            throws UserNotFound {

        int rowsCount = template.update(
                AirplaneQueryMapper.DELETE_USER_BY_USERNAME_QUERY,
                userName
        );

        if (rowsCount == 0) {
            throw new UserNotFound(
                    "User with username " + userName + " not found."
            );
        }

        return true;
    }
}

