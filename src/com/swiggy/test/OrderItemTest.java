package com.swiggy.test;

import com.swiggy.DAOImpl.OrderItemDAOImpl;
import com.swiggy.module.OrderItem;

public class OrderItemTest {

    public static void main(String[] args) {

        OrderItemDAOImpl dao = new OrderItemDAOImpl();

        OrderItem item = new OrderItem();

        item.setOrderItemID(1);
        item.setOrderID(1);
        item.setMenuID(1);
        item.setQuantity(2);
        item.setItemTotal(500);

        dao.addOrderItem(item);
    }
}