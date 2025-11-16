package com.restuarantapp.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.restuarantapp.mapper.ModelMapperConfig;
import com.restuarantapp.model.AddressDto;
import com.restuarantapp.model.Brand;
import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.MenuItem;
import com.restuarantapp.model.MenuItemRequest;
import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.RestaurantBrandRequest;
import com.restuarantapp.model.RestaurantDetailsDTO;
import com.restuarantapp.model.RestaurantMenuRequest;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;
import com.restuarantapp.repo.IRestaurantRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantServiceImpl implements IRestaurantService {

	private final IRestaurantRepo restaurantRepo;
	private final ModelMapperConfig mapperConfig;

	private final ModelMapper mapper;

	@Override
	public void createRestaurant(RestaurantRequest restaurantDto) {

	}

	@Override
	public void updateRestaurant(int restaurantId, Set<MenuItemRequest> menuItemDtos) {
		Restaurant restaurant = restaurantRepo.findById(restaurantId)
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));
		
		if(restaurant!=null) {
			Set<MenuItem> menuItems= menuItemDtos.stream()
					.map(menuDto -> mapper.map(menuDto, MenuItem.class))
					.collect(Collectors.toSet());
			restaurant.setMenuItems(menuItems);
			restaurantRepo.save(restaurant);
		}
	}

	@Override
	public List<RestaurantResponse> getAllRestaurant() {
		return restaurantRepo.findAll().stream().map(rest-> mapperConfig.toRestaurantResponse(rest)).toList();
	}

	@Override
	public void createMoreThanOneRestaurant(List<RestaurantRequest> restaurantDto) {
		restaurantRepo.saveAll(restaurantDto.stream().map(rt -> mapperConfig.toRestaurantEntity(rt)).toList());
	}


	@Override
	public List<RestaurantDetailsDTO> getAllRestaurantByBrand(Integer brandId) {
		return restaurantRepo.findByBrandId(brandId);
	}

	@Override
	public void deleteRestaurant(Integer restaurantId) {
		restaurantRepo.deleteById(restaurantId);
	}

	@Override
	public void updateRestaurantCuisine(int restaurantId, List<CuisineRequest> cuisineDtos) {
		Restaurant restaurant = restaurantRepo.findById(restaurantId)
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantId));
		
		if(restaurant!=null) {
			Set<Cuisine> cuisines= cuisineDtos.stream()
					.map(cuisineDT -> mapper.map(cuisineDT, Cuisine.class))
					.collect(Collectors.toSet());
			restaurant.setCuisines(cuisines);
			restaurantRepo.save(restaurant);
		}
	}
	
	@Override
	public List<RestaurantResponse> getAllRestByCusinie(Integer cuisineId) {
		
		return restaurantRepo.findByCuisineId(cuisineId).stream().map(rest-> mapperConfig.toRestaurantResponse(rest)).toList();
	}

	@Override
	public void updateRestaurantBrand(RestaurantBrandRequest restaurantBrandRequest) {
		Restaurant restaurant = restaurantRepo.findById(restaurantBrandRequest.getRestaurantId())
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restaurantBrandRequest.getRestaurantId()));
		
		if(restaurant!=null) {
			restaurant.setBrand(mapper.map(restaurantBrandRequest.getBrand(), Brand.class));
			restaurantRepo.save(restaurant);
		}		
	}

	@Override
	public List<RestaurantResponse> updateRestaurantMenu(RestaurantMenuRequest restaurantMenuRequest, Integer restId) {
		Restaurant restaurant = restaurantRepo.findById(restId)
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + restId));
		
		if(restaurant!=null) {

			Set<MenuItem> menuItems= restaurantMenuRequest.getMenuItems().stream().map(menu -> mapper.map(menu, MenuItem.class))
					.collect(Collectors.toSet());
			
			
			if(restaurant.getMenuItems().size()>0) {
				menuItems.addAll(restaurant.getMenuItems());
			}
			
			restaurant.setMenuItems(menuItems);
			
			System.out.println("menuItems=========> "+restaurant);
			
			restaurantRepo.save(restaurant);
		}	
		return getAllRestaurant();
	}

}
