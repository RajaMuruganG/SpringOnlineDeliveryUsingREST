package com.restuarantapp.model;

import java.util.List;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.restuarantapp.enumc.Cuisines;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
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
@Entity
@ToString(exclude = {"restaurants"})
public class Cuisine {
	
	@Id
	@SequenceGenerator(name = "cuisine_gen", sequenceName = "cuisine_seq", initialValue = 10000, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "cuisine_gen")
	private Integer cuisineId;
	
	@Enumerated(EnumType.STRING)
	private Cuisines cuisineName;

	@ManyToMany(mappedBy = "cuisines")
	@JsonIgnore
	private Set<Restaurant> restaurants;

	@Override
	public int hashCode() {
		return Objects.hash(cuisineId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cuisine other = (Cuisine) obj;
		return Objects.equals(cuisineId, other.cuisineId);
	}
	
}
