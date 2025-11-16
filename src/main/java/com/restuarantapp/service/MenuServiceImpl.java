package com.restuarantapp.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.restuarantapp.mapper.ModelMapperConfig;
import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.MenuItem;
import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.MenuItemResponse;
import com.restuarantapp.repo.IMenuRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements IMenuService {

	private final IMenuRepo menuRepo;
	private final ModelMapperConfig mapperConfig;
	private final ModelMapper mapper;

	@Override
	public void addAllMenuItems(List<MenuItemRequest> menuItems) {
		menuRepo.saveAll(menuItems.stream().map(mt -> mapperConfig.toMenuItemEntity(mt)).toList());
	}

	@Override
	public void createMenu(MenuItemRequest menuItemDto) {
		menuRepo.save(mapperConfig.toMenuItemEntity(menuItemDto));
	}

	@Override
	public void updateMenu(MenuItemRequest menuItemDto) {
		menuRepo.save(mapperConfig.toMenuItemEntity(menuItemDto));
	}

	@Override
	public void deletMenu(Integer menuId) {
		menuRepo.deleteById(menuId);
	}

	@Override
	public List<MenuItemResponse> getAllMenu() {
		return menuRepo.findAll().stream().map(menu -> mapperConfig.toMenuItemResponse(menu)).toList();
	}

	@Override
	public void updateMenuCuisines(Integer itemId, CuisineRequest cuisineDto) {
		MenuItem menuItem = menuRepo.findById(itemId).orElseThrow(() -> new RuntimeException("No Menu Item Founf"));
		if (menuItem.getItemId() != null) {
			menuItem.setCuisine(mapper.map(cuisineDto, Cuisine.class));
			menuRepo.save(menuItem);
		}
	}

}
