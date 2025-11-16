package com.restuarantapp.service;

import java.util.List;

import com.restuarantapp.enumc.Cuisines;
import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.CuisineResponse;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;

public interface ICuisnieService {

	
	void addAllCuisines(List<CuisineRequest> cuisineDto);
	
	void createCuisine(CuisineRequest cuisineDto);
	
	void updateCuisine(CuisineRequest cuisineDto);
	
	void deleteCuisine(Integer cuisineId);
	
	CuisineResponse getCuisine(Cuisines cuisines);
	
	List<CuisineResponse> getAllCuisine();
	
	List<RestaurantResponse> getAllRestByCusinie(Integer cuisineId);

	
}
