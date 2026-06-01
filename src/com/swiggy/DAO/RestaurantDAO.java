package com.swiggy.DAO;

import java.util.List;
import com.swiggy.module.Restaurant;

public interface RestaurantDAO {

    void addRestaurant(Restaurant restaurant);

    void updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(int restaurantID);

    Restaurant getRestaurant(int restaurantID);

    List<Restaurant> getAllRestaurants();
}