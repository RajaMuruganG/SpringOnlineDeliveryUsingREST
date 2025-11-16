package com.restuarantapp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.RestaurantDetailsDTO;
import com.restuarantapp.model.RestaurantRequest;

public interface IRestaurantRepo extends JpaRepository<Restaurant, Integer> {

	
	@Query("""
			SELECT new com.restuarantapp.model.RestaurantDetailsDTO(r.restaurantId,
			 r.restaurantType, r.rating, a.location,a.city
			 ) 
			from Restaurant r
			INNER JOIN r.address a
			INNER JOIN r.brand b where b.brandId = ?1
			""")
	List<RestaurantDetailsDTO> findByBrandId(Integer brandId);
	
	@Query("""
			FROM Restaurant r 
			INNER JOIN r.cuisines c
			WHERE c.cuisineId = ?1
			""")
	List<Restaurant> findByCuisineId(Integer cusineId);
}
