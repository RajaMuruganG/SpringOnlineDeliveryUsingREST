package com.restuarantapp.service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.restuarantapp.enumc.Cuisines;
import com.restuarantapp.mapper.ModelMapperConfig;
import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.CuisineResponse;
import com.restuarantapp.model.RestaurantRequest;
import com.restuarantapp.model.RestaurantResponse;
import com.restuarantapp.repo.ICuisineRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CuisineServiceImpl implements ICuisnieService {

	private final ICuisineRepo cuisineRepo;
	private final ModelMapperConfig mapperConfig;

	@Override
	public void addAllCuisines(List<CuisineRequest> cuisineDto) {
		cuisineRepo.saveAll(cuisineDto.stream().map(ct -> mapperConfig.toCuisineEntity(ct)).toList());
	}

	@Override
	public void createCuisine(CuisineRequest cuisineDto) {
		cuisineRepo.save(mapperConfig.toCuisineEntity(cuisineDto));
	}

	@Override
	public void updateCuisine(CuisineRequest cuisineDto) {
		cuisineRepo.save(mapperConfig.toCuisineEntity(cuisineDto));
	}

	@Override
	public void deleteCuisine(Integer cuisineId) {
		cuisineRepo.deleteById(cuisineId);
	}

	@Override
	public List<CuisineResponse> getAllCuisine() {
		List<CuisineResponse> cuisines = cuisineRepo.findAll().stream()
				.map(cuisine -> mapperConfig.toCuisineResponse(cuisine)).toList();

		return cuisines;
	}

	@Override
	public CuisineResponse getCuisine(Cuisines cuisines) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RestaurantResponse> getAllRestByCusinie(Integer cuisineId) {

		return cuisineRepo.findByCusineId(cuisineId).stream().map(rest -> mapperConfig.toRestaurantResponse(rest)).toList();
	}

	

}
