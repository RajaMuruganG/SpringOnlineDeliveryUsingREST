package com.restuarantapp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restuarantapp.model.Brand;

public interface IBrandRepo extends JpaRepository<Brand, Integer> {

	
}
