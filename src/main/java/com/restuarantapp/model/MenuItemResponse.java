package com.restuarantapp.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
//@ToString(exclude = "cuisine")
public class MenuItemResponse {

	private Integer itemId;
	private String itemName;
	private double price;
	private String itemType; //VEG, NonVeg
	@JsonIgnore
	private CuisineRequest cuisine;
	
}
 