package com.swiggy.DAO;

import java.util.List;
import com.swiggy.module.Menu;

public interface MenuDAO {

    void addMenu(Menu menu);

    void updateMenu(Menu menu);

    void deleteMenu(int menuID);

    Menu getMenu(int menuID);

    List<Menu> getAllMenus();
}