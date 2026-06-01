package com.swiggy.test;

import java.sql.Timestamp;

import com.swiggy.DAOImpl.UserDAOImpl;
import com.swiggy.module.User;

public class UserTest {

    public static void main(String[] args) {

        UserDAOImpl dao = new UserDAOImpl();

        User user = new User();

        user.setUserId(1);
        user.setName("Chandana");
        user.setEmail("chandana@gmail.com");
        user.setRole("CUSTOMER");
        user.setLastLoginDate(new Timestamp(System.currentTimeMillis()));

        dao.addUser(user);

        System.out.println("Record Inserted");
    }
}