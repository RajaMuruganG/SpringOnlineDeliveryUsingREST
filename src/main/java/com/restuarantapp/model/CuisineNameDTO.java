package com.restuarantapp.model;

import java.util.List;
import java.util.Set;

import com.restuarantapp.enumc.Cuisines;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CuisineNameDTO {
	
	private Integer cuisineId;
	
	@Enumerated(EnumType.STRING)
	private Cuisines cuisineName;

	
}
