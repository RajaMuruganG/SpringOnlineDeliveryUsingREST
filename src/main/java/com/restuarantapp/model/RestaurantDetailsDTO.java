package com.restuarantapp.model;

import java.util.Set;

import com.restuarantapp.enumc.CategoryType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;


@AllArgsConstructor
@Getter
@ToString
public class RestaurantDetailsDTO {

	private Integer restaurantId;

	private String restaurantType;
	private double rating;
	private String location;
	private String city;
	
//	private Set<CuisineDto> cuisines;
	
}
