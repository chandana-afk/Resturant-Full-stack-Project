package com.swiggy.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.swiggy.DAO.OrderItemDAO;
import com.swiggy.module.OrderItem;
import com.swiggy.utility.DbConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO orderitem VALUES(?,?,?,?,?)";

    private static final String UPDATE_QUERY =
            "UPDATE orderitem SET OrderID=?, MenuID=?, Quantity=?, ItemTotal=? WHERE OrderItemID=?";

    private static final String DELETE_QUERY =
            "DELETE FROM orderitem WHERE OrderItemID=?";

    private static final String GET_ORDERITEM_QUERY =
            "SELECT * FROM orderitem WHERE OrderItemID=?";

    private static final String GET_ALL_ORDERITEMS_QUERY =
            "SELECT * FROM orderitem";

    Connection conn = DbConnection.getConnection();

    @Override
    public void addOrderItem(OrderItem item) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY);

            pstmt.setInt(1, item.getOrderItemID());
            pstmt.setInt(2, item.getOrderID());
            pstmt.setInt(3, item.getMenuID());
            pstmt.setInt(4, item.getQuantity());
            pstmt.setDouble(5, item.getItemTotal());

            pstmt.executeUpdate();

            System.out.println("Order Item Added Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrderItem(OrderItem item) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY);

            pstmt.setInt(1, item.getOrderID());
            pstmt.setInt(2, item.getMenuID());
            pstmt.setInt(3, item.getQuantity());
            pstmt.setDouble(4, item.getItemTotal());
            pstmt.setInt(5, item.getOrderItemID());

            pstmt.executeUpdate();

            System.out.println("Order Item Updated Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemID) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY);

            pstmt.setInt(1, orderItemID);

            pstmt.executeUpdate();

            System.out.println("Order Item Deleted Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int orderItemID) {

        OrderItem item = null;

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_ORDERITEM_QUERY);

            pstmt.setInt(1, orderItemID);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                item = new OrderItem();

                item.setOrderItemID(rs.getInt("OrderItemID"));
                item.setOrderID(rs.getInt("OrderID"));
                item.setMenuID(rs.getInt("MenuID"));
                item.setQuantity(rs.getInt("Quantity"));
                item.setItemTotal(rs.getDouble("ItemTotal"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return item;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        List<OrderItem> items = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_ALL_ORDERITEMS_QUERY);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemID(rs.getInt("OrderItemID"));
                item.setOrderID(rs.getInt("OrderID"));
                item.setMenuID(rs.getInt("MenuID"));
                item.setQuantity(rs.getInt("Quantity"));
                item.setItemTotal(rs.getDouble("ItemTotal"));

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }
}