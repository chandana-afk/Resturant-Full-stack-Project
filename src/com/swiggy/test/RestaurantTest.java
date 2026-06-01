package com.swiggy.test;

import com.swiggy.DAOImpl.RestaurantDAOImpl;
import com.swiggy.module.Restaurant;

public class RestaurantTest {

    public static void main(String[] args) {

        RestaurantDAOImpl dao = new RestaurantDAOImpl();

        Restaurant r = new Restaurant();

        r.setRestaurantID(102);
        r.setName("Meghana Foods");
        r.setCuisineType("Biryani");
        r.setDeliveryTime(30);
        r.setAddress("Bangalore");
        r.setAdminUserID(1);
        r.setRating(4.5);
        r.setActive(true);

        dao.addRestaurant(r);
    }
}