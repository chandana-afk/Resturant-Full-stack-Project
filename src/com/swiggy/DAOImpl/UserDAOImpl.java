package com.swiggy.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.swiggy.DAO.UserDAO;
import com.swiggy.module.User;
import com.swiggy.utility.DbConnection;

public class UserDAOImpl implements UserDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO user(userId, name, email, role, Lastlogin_date) VALUES (?, ?, ?, ?, ?)";

    private static final String UPDATE_QUERY =
            "UPDATE user SET name=?, email=?, role=?, Lastlogin_date=? WHERE userId=?";

    private static final String DELETE_QUERY =
            "DELETE FROM user WHERE userId=?";

    private static final String GET_USER_QUERY =
            "SELECT * FROM user WHERE userId=?";

    private static final String GET_ALL_USERS_QUERY =
            "SELECT * FROM user";

    Connection conn = DbConnection.getConnection();

    @Override
    public void addUser(User newUser) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY);

            pstmt.setInt(1, newUser.getUserId());
            pstmt.setString(2, newUser.getName());
            pstmt.setString(3, newUser.getEmail());
            pstmt.setString(4, newUser.getRole());
            pstmt.setTimestamp(5, newUser.getLastLoginDate());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User Added Successfully");
            } else {
                System.out.println("User Not Added");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateUser(User newUser) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY);

            pstmt.setString(1, newUser.getName());
            pstmt.setString(2, newUser.getEmail());
            pstmt.setString(3, newUser.getRole());
            pstmt.setTimestamp(4, newUser.getLastLoginDate());
            pstmt.setInt(5, newUser.getUserId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User Updated Successfully");
            } else {
                System.out.println("User Not Updated");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteUser(int userId) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY);

            pstmt.setInt(1, userId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User Deleted Successfully");
            } else {
                System.out.println("User Not Deleted");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User getUser(int userId) {

        User user = null;

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_USER_QUERY);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setCreatedDate(rs.getTimestamp("created_date"));
                user.setLastLoginDate(rs.getTimestamp("Lastlogin_date"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_ALL_USERS_QUERY);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setCreatedDate(rs.getTimestamp("created_date"));
                user.setLastLoginDate(rs.getTimestamp("Lastlogin_date"));

                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
}