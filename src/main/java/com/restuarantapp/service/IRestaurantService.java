package com.restuarantapp.service;

import java.util.List;
import java.util.Set;

import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.RestaurantBrandRequest;
import com.restuarantapp.model.RestaurantDetailsDTO;
import com.restuarantapp.model.RestaurantMenuRequest;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;

public interface IRestaurantService {

	void createMoreThanOneRestaurant(List<RestaurantRequest> restaurantDto);
	
	void createRestaurant(RestaurantRequest restaurantDto);
	
	void deleteRestaurant(Integer restaurantId);
	
	List<RestaurantResponse> getAllRestaurant();
	
	void updateRestaurant(int restaurantId, Set<MenuItemRequest> menuItemDtos);
	
	void updateRestaurantCuisine(int restaurantId, List<CuisineRequest> cuisineDtos);

	List<RestaurantDetailsDTO> getAllRestaurantByBrand(Integer brandId);
	
	List<RestaurantResponse> getAllRestByCusinie(Integer cuisineId);

	void updateRestaurantBrand(RestaurantBrandRequest restaurantBrandRequest);

	List<RestaurantResponse> updateRestaurantMenu(RestaurantMenuRequest restaurantMenuRequest, Integer restId);
}


