package com.swiggy.DAO;

import java.util.List;
import com.swiggy.module.OrderItem;

public interface OrderItemDAO {

    void addOrderItem(OrderItem item);

    void updateOrderItem(OrderItem item);

    void deleteOrderItem(int orderItemID);

    OrderItem getOrderItem(int orderItemID);

    List<OrderItem> getAllOrderItems();
}