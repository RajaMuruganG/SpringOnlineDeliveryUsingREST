package com.restuarantapp.enumc;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum CategoryType {

	VEG("Veg"),
	NONVEG("Non Veg");
	
	private String categoryType;
}
