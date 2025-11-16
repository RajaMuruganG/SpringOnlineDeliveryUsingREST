package com.restuarantapp.model;


import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.restuarantapp.enumc.CategoryType;
import com.restuarantapp.enumc.Cuisines;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
//@ToString(exclude = {"menuItems","cuisines"})
public class RestaurantResponse {

	private String restaurantName;
	
	private Integer restaurantId;

	private String restaurantType;

	private double rating;

	private AddressDto address;

//	@JsonIgnore
	private Set<MenuItemResponse> menuItems;

//	@JsonIgnore
	private BrandRespone brand;

//	@JsonIgnore
	private Set<CuisineResponse> cuisines;

	private Set<String> serviceType;

}
