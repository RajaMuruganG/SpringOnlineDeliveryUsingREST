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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restuarantapp.model.BrandRequest;
import com.restuarantapp.model.BrandRespone;
import com.restuarantapp.service.IBrandService;

@RestController
@RequestMapping("/api/delivery")
public class BrandController {

	
	@Autowired
	IBrandService brandService;
	
	@PostMapping("/brand")
	public void createBrand(@RequestBody List<BrandRequest> brandRequest){
		brandService.createMoreThanOneBrand(brandRequest);
	}
	
	@GetMapping("/brand")
	public List<BrandRespone> getAllBrand(){
		return brandService.getAllBrands();
	}
	
	@PutMapping("/brand/{brandId}")
	public void updateBrand(@RequestBody BrandRequest brandRequest,@PathVariable Integer brandId){
		brandService.updateBrand(brandRequest, brandId);
	}
	
	@DeleteMapping("/brand/{brandId}")
	public void deleteBrand(@PathVariable Integer brandId){
		brandService.deletBrand(brandId);
	}
}
