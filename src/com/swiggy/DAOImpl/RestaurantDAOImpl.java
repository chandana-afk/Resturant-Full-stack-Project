package com.swiggy.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.swiggy.DAO.RestaurantDAO;
import com.swiggy.module.Restaurant;
import com.swiggy.utility.DbConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO restaurant VALUES(?,?,?,?,?,?,?,?)";

    private static final String UPDATE_QUERY =
            "UPDATE restaurant SET Name=?, CuisineType=?, DeliveryTime=?, Address=?, AdminUserID=?, Rating=?, IsActive=? WHERE RestaurantID=?";

    private static final String DELETE_QUERY =
            "DELETE FROM restaurant WHERE RestaurantID=?";

    private static final String GET_RESTAURANT_QUERY =
            "SELECT * FROM restaurant WHERE RestaurantID=?";

    private static final String GET_ALL_RESTAURANTS_QUERY =
            "SELECT * FROM restaurant";

    Connection conn = DbConnection.getConnection();

    @Override
    public void addRestaurant(Restaurant restaurant) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY);

            pstmt.setInt(1, restaurant.getRestaurantID());
            pstmt.setString(2, restaurant.getName());
            pstmt.setString(3, restaurant.getCuisineType());
            pstmt.setInt(4, restaurant.getDeliveryTime());
            pstmt.setString(5, restaurant.getAddress());
            pstmt.setInt(6, restaurant.getAdminUserID());
            pstmt.setDouble(7, restaurant.getRating());
            pstmt.setBoolean(8, restaurant.isActive());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Restaurant Added Successfully");
            } else {
                System.out.println("Restaurant Not Added");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getCuisineType());
            pstmt.setInt(3, restaurant.getDeliveryTime());
            pstmt.setString(4, restaurant.getAddress());
            pstmt.setInt(5, restaurant.getAdminUserID());
            pstmt.setDouble(6, restaurant.getRating());
            pstmt.setBoolean(7, restaurant.isActive());
            pstmt.setInt(8, restaurant.getRestaurantID());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Restaurant Updated Successfully");
            } else {
                System.out.println("Restaurant Not Updated");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int restaurantID) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY);

            pstmt.setInt(1, restaurantID);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Restaurant Deleted Successfully");
            } else {
                System.out.println("Restaurant Not Deleted");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantID) {

        Restaurant restaurant = null;

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_RESTAURANT_QUERY);

            pstmt.setInt(1, restaurantID);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantID(rs.getInt("RestaurantID"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserID(rs.getInt("AdminUserID"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return restaurant;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_ALL_RESTAURANTS_QUERY);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantID(rs.getInt("RestaurantID"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisineType(rs.getString("CuisineType"));
                restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setAdminUserID(rs.getInt("AdminUserID"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurant.setActive(rs.getBoolean("IsActive"));

                restaurants.add(restaurant);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return restaurants;
    }
}