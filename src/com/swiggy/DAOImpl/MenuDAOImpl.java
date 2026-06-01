package com.swiggy.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.swiggy.DAO.MenuDAO;
import com.swiggy.module.Menu;
import com.swiggy.utility.DbConnection;

public class MenuDAOImpl implements MenuDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO menu VALUES(?,?,?,?,?,?,?,?,?,?)";

    private static final String UPDATE_QUERY =
            "UPDATE menu SET RestaurantID=?, ItemName=?, Description=?, Price=?, IsAvailable=?, Category=?, UpdatedAt=? WHERE MenuID=?";

    private static final String DELETE_QUERY =
            "DELETE FROM menu WHERE MenuID=?";

    private static final String GET_MENU_QUERY =
            "SELECT * FROM menu WHERE MenuID=?";

    private static final String GET_ALL_MENUS_QUERY =
            "SELECT * FROM menu";

    Connection conn = DbConnection.getConnection();

    @Override
    public void addMenu(Menu menu) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY);

            pstmt.setInt(1, menu.getMenuID());
            pstmt.setInt(2, menu.getRestaurantID());
            pstmt.setString(3, menu.getItemName());
            pstmt.setString(4, menu.getDescription());
            pstmt.setDouble(5, menu.getPrice());
            pstmt.setBoolean(6, menu.isAvailable());
            pstmt.setString(7, menu.getCategory());
            pstmt.setTimestamp(8, menu.getCreatedAt());
            pstmt.setTimestamp(9, menu.getUpdatedAt());
            pstmt.setTimestamp(10, menu.getDeletedAt());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Menu Added Successfully");
            } else {
                System.out.println("Menu Not Added");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMenu(Menu menu) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY);

            pstmt.setInt(1, menu.getRestaurantID());
            pstmt.setString(2, menu.getItemName());
            pstmt.setString(3, menu.getDescription());
            pstmt.setDouble(4, menu.getPrice());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setString(6, menu.getCategory());
            pstmt.setTimestamp(7, menu.getUpdatedAt());
            pstmt.setInt(8, menu.getMenuID());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Menu Updated Successfully");
            } else {
                System.out.println("Menu Not Updated");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMenu(int menuID) {

        try {
            PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY);

            pstmt.setInt(1, menuID);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Menu Deleted Successfully");
            } else {
                System.out.println("Menu Not Deleted");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Menu getMenu(int menuID) {

        Menu menu = null;

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_MENU_QUERY);

            pstmt.setInt(1, menuID);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuID(rs.getInt("MenuID"));
                menu.setRestaurantID(rs.getInt("RestaurantID"));
                menu.setItemName(rs.getString("ItemName"));
                menu.setDescription(rs.getString("Description"));
                menu.setPrice(rs.getDouble("Price"));
                menu.setAvailable(rs.getBoolean("IsAvailable"));
                menu.setCategory(rs.getString("Category"));
                menu.setCreatedAt(rs.getTimestamp("CreatedAt"));
                menu.setUpdatedAt(rs.getTimestamp("UpdatedAt"));
                menu.setDeletedAt(rs.getTimestamp("DeletedAt"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menu;
    }

    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menus = new ArrayList<>();

        try {
            PreparedStatement pstmt = conn.prepareStatement(GET_ALL_MENUS_QUERY);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuID(rs.getInt("MenuID"));
                menu.setRestaurantID(rs.getInt("RestaurantID"));
                menu.setItemName(rs.getString("ItemName"));
                menu.setDescription(rs.getString("Description"));
                menu.setPrice(rs.getDouble("Price"));
                menu.setAvailable(rs.getBoolean("IsAvailable"));
                menu.setCategory(rs.getString("Category"));
                menu.setCreatedAt(rs.getTimestamp("CreatedAt"));
                menu.setUpdatedAt(rs.getTimestamp("UpdatedAt"));
                menu.setDeletedAt(rs.getTimestamp("DeletedAt"));

                menus.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menus;
    }
}