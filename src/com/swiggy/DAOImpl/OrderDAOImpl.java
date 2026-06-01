package com.swiggy.DAOImpl;

import java.sql.*;
import java.util.*;

import com.swiggy.DAO.OrderDAO;
import com.swiggy.module.OrderTable;
import com.swiggy.utility.DbConnection;

public class OrderDAOImpl implements OrderDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO ordertable VALUES(?,?,?,?,?,?,?)";

    private static final String UPDATE_QUERY =
            "UPDATE ordertable SET UserID=?, RestaurantID=?, OrderDate=?, TotalAmount=?, Status=?, PaymentMethod=? WHERE OrderID=?";

    private static final String DELETE_QUERY =
            "DELETE FROM ordertable WHERE OrderID=?";

    private static final String GET_ORDER_QUERY =
            "SELECT * FROM ordertable WHERE OrderID=?";

    private static final String GET_ALL_ORDERS_QUERY =
            "SELECT * FROM ordertable";

    Connection conn = DbConnection.getConnection();

    @Override
    public void addOrder(OrderTable order) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY);

            pstmt.setInt(1, order.getOrderID());
            pstmt.setInt(2, order.getUserID());
            pstmt.setInt(3, order.getRestaurantID());
            pstmt.setTimestamp(4, order.getOrderDate());
            pstmt.setDouble(5, order.getTotalAmount());
            pstmt.setString(6, order.getStatus());
            pstmt.setString(7, order.getPaymentMethod());

            pstmt.executeUpdate();

            System.out.println("Order Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrder(OrderTable order) {
    }

    @Override
    public void deleteOrder(int orderID) {
    }

    @Override
    public OrderTable getOrder(int orderID) {
        return null;
    }

    @Override
    public List<OrderTable> getAllOrders() {
        return new ArrayList<>();
    }
}