package com.restuarantapp.enumc;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Cuisines {

	SOUTHINDIAN("South Indian"),
	NORTHINDIAN("North Indian"),
	CHINESE("Chinese"),
	ASIAN("Asian"),
	ARABIAN("Arabian"),
	ITALIAN("Italian"),
	CONTI("Continental");
	
	private String cuisineType;
}
