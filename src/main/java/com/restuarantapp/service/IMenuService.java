package com.restuarantapp.service;

import java.awt.MenuItem;
import java.util.List;

import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.MenuItemResponse;

public interface IMenuService {

	void addAllMenuItems(List<MenuItemRequest> menuItems);
	void createMenu(MenuItemRequest menuItemDto);
	void updateMenu(MenuItemRequest menuItemDto);
	void deletMenu(Integer menuId);
	List<MenuItemResponse> getAllMenu();
	void updateMenuCuisines(Integer itemId, CuisineRequest cuisineDto);
	
	
}
