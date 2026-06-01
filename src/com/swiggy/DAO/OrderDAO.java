package com.swiggy.DAO;

import java.util.List;
import com.swiggy.module.OrderTable;

public interface OrderDAO {

    void addOrder(OrderTable order);

    void updateOrder(OrderTable order);

    void deleteOrder(int orderID);

    OrderTable getOrder(int orderID);

    List<OrderTable> getAllOrders();
}