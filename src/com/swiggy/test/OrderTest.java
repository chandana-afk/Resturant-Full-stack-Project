package com.swiggy.test;

import java.sql.Timestamp;

import com.swiggy.DAOImpl.OrderDAOImpl;
import com.swiggy.module.OrderTable;

public class OrderTest {

    public static void main(String[] args) {

        OrderDAOImpl dao = new OrderDAOImpl();

        OrderTable order = new OrderTable();

        order.setOrderID(1);
        order.setUserID(1);
        order.setRestaurantID(101);
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        order.setTotalAmount(500);
        order.setStatus("DELIVERED");
        order.setPaymentMethod("UPI");

        dao.addOrder(order);
    }
}