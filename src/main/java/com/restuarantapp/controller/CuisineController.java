package com.restuarantapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.CuisineResponse;
import com.restuarantapp.service.ICuisnieService;

@RestController
@RequestMapping("/api/delivery")
public class CuisineController {

	
	@Autowired
	ICuisnieService cuisnieService;
	
	@PostMapping("/cuisines")
	public void addCuisine(@RequestBody CuisineRequest cuisineRequests) {
		cuisnieService.createCuisine(cuisineRequests);
	}
	
	
	@GetMapping("/cuisines")
	public List<CuisineResponse> getAllCuisine() {
		return cuisnieService.getAllCuisine();
	}
	
	@DeleteMapping("/cuisine/{cuisineId}")
	public void deleteCuisine(@PathVariable Integer cuisineId) {
		cuisnieService.deleteCuisine(cuisineId);
	}
}
