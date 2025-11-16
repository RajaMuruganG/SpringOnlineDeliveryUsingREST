package com.restuarantapp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.MenuItem;
import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.RestaurantRequest;

public interface ICuisineRepo extends JpaRepository<Cuisine, Integer> {
	
	
	@Query("""
			SELECT r FROM Cuisine c INNER JOIN c.restaurants r 
			WHERE c.cuisineId = ?1
			""")
	List<Restaurant> findByCusineId(Integer cuisineId);
}
