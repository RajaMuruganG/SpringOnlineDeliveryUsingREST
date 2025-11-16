package com.restuarantapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.MenuItemResponse;
import com.restuarantapp.service.IMenuService;

@RestController
@RequestMapping("/api/delivery")
public class MenuController {

	@Autowired
	IMenuService iMenuService;
	
	@PostMapping("/menuitem")
	public void addMenuItem(@RequestBody List<MenuItemRequest> menuItemRequest) {
		iMenuService.addAllMenuItems(menuItemRequest);
	}
	

	@PutMapping("/menuitem")
	public void updateMenuItem(@RequestBody MenuItemRequest menuItemRequest) {
		iMenuService.updateMenu(menuItemRequest);
	}
	
	@GetMapping("/menuitem")
	public List<MenuItemResponse> getAllMenuItem() {
		return iMenuService.getAllMenu();
	}
	
	@DeleteMapping("/menuitem/{menuItemId}")
	public void updateMenuItem(@PathVariable Integer menuItemId) {
		iMenuService.deletMenu(menuItemId);
	}
}
