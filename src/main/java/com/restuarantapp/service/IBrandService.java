package com.restuarantapp.service;

import java.util.List;

import com.restuarantapp.model.Brand;
import com.restuarantapp.model.BrandRequest;
import com.restuarantapp.model.BrandRespone;
import com.restuarantapp.model.RestaurantRequest;

public interface IBrandService {

	void createBrand(BrandRequest brandReq);
	
	void updateBrand(BrandRequest brandReq, Integer brandId);
	
	void deletBrand(Integer brandId);
	
	void createMoreThanOneBrand(List<BrandRequest>  brands);
	List<BrandRespone> getAllBrands();
	
}

