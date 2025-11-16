package com.restuarantapp.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import com.restuarantapp.model.Brand;
import com.restuarantapp.model.BrandRequest;
import com.restuarantapp.model.BrandRespone;
import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.CuisineResponse;
import com.restuarantapp.model.MenuItem;
import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.MenuItemResponse;
import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;

@Component
public class ModelMapperConfig {

	@Autowired
	ModelMapper mapper;

	public Cuisine toCuisineEntity(CuisineRequest cuisineReq) {
		return mapper.map(cuisineReq, Cuisine.class);
	}

	public CuisineResponse toCuisineResponse(Cuisine cuisine) {
		return mapper.map(cuisine, CuisineResponse.class);
	}
	
	public MenuItem toMenuItemEntity(MenuItemRequest menuItemDto) {
		return mapper.map(menuItemDto, MenuItem.class);
	}

	public MenuItemResponse toMenuItemResponse(MenuItem menuItem) {
		return mapper.map(menuItem, MenuItemResponse.class);
	}
	
	public Restaurant toRestaurantEntity(RestaurantRequest restaurantDto) {
		return mapper.map(restaurantDto, Restaurant.class);
	}

	public RestaurantResponse toRestaurantResponse(Restaurant restaurant) {
		return mapper.map(restaurant, RestaurantResponse.class);
	}
	
	public Brand toBrandEnity(BrandRequest brandRequest) {
		return mapper.map(brandRequest, Brand.class);
	}

	public BrandRespone toBrandResponse(Brand brand) {
		return mapper.map(brand, BrandRespone.class);
	}

}
