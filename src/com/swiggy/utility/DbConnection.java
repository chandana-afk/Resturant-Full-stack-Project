package com.swiggy.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/swiggy";

    private static final String USER = "root";

    // Replace with your actual MySQL password
    private static final String PASSWORD = "Chandu@123";

    public static Connection getConnection() {

        Connection conn = null;

        try {

            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL JDBC Driver Not Found!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return conn;
    }

    // Test Connection
    public static void main(String[] args) {

        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("Connection Established");
        } else {
            System.out.println("Connection Failed");
        }
    }
}