package com.restuarantapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.RestaurantBrandRequest;
import com.restuarantapp.model.RestaurantMenuRequest;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;
import com.restuarantapp.service.IRestaurantService;

@RestController
@RequestMapping("/api/delivery")
public class RestaurantController {

	@Autowired
	IRestaurantService restaurantService;

	@PostMapping("/restaurant")
	public void addRestaurant(@RequestBody RestaurantRequest restaurantRequest) {
		restaurantService.createMoreThanOneRestaurant(List.of(restaurantRequest));
	}

	@GetMapping("/restaurant")
	public List<RestaurantResponse> getRestaurant() {
		return restaurantService.getAllRestaurant();
	}

	@PutMapping("/restaurant/brand")
	public void updateRestaurantBrand(@RequestBody RestaurantBrandRequest restaurantBrandRequest) {
		restaurantService.updateRestaurantBrand(restaurantBrandRequest);
	}

	@PutMapping("/restaurant/menuItem/{restId}")
	public List<RestaurantResponse> updateRestaurantMenuItem(@RequestBody RestaurantMenuRequest restaurantMenuRequest,
			@PathVariable Integer restId) {
		return restaurantService.updateRestaurantMenu(restaurantMenuRequest, restId);
	}

}
