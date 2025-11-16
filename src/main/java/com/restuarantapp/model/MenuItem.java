package com.restuarantapp.model;


import java.util.Objects;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Entity
@ToString(exclude = "cuisine")
public class MenuItem {

	@Id
	@SequenceGenerator(name = "menu_gen", sequenceName = "menu_seq", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "menu_gen")
	private Integer itemId;
	private String itemName;
	private double price;
	private String itemType; //VEG, NonVeg
	
	@ManyToOne
	@JoinColumn(name = "cuisine_id")
	private Cuisine cuisine;

	@Override
	public int hashCode() {
		return Objects.hash(itemId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MenuItem other = (MenuItem) obj;
		return Objects.equals(itemId, other.itemId);
	}
	
}
 