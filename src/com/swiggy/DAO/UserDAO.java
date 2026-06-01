package com.swiggy.DAO;

import java.util.List;
import com.swiggy.module.User;

public interface UserDAO {

    void addUser(User newUser);

    void updateUser(User newUser);

    void deleteUser(int userId);

    User getUser(int userId);

    List<User> getAllUsers();
}