package com.restuarantapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Address {
	
	@Id
	@SequenceGenerator(name = "address_gen", sequenceName = "address_seq", initialValue = 100, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.AUTO, generator = "address_gen")
	private Integer addressId;
	private String location;
	private String city;
	private String state;

}
