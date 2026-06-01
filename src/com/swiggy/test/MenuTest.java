package com.swiggy.test;

import java.sql.Timestamp;

import com.swiggy.DAOImpl.MenuDAOImpl;
import com.swiggy.module.Menu;

public class MenuTest {

    public static void main(String[] args) {

        MenuDAOImpl dao = new MenuDAOImpl();

        Menu menu = new Menu();

        menu.setMenuID(1);
        menu.setRestaurantID(101);
        menu.setItemName("Chicken Biryani");
        menu.setDescription("Special Hyderabadi Biryani");
        menu.setPrice(250.00);
        menu.setAvailable(true);
        menu.setCategory("Biryani");

        Timestamp now =
                new Timestamp(System.currentTimeMillis());

        menu.setCreatedAt(now);
        menu.setUpdatedAt(now);
        menu.setDeletedAt(null);

        dao.addMenu(menu);

        System.out.println("Menu Added");
    }
}