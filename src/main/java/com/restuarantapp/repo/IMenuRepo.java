package com.restuarantapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restuarantapp.model.MenuItem;
import com.restuarantapp.model.Restaurant;

public interface IMenuRepo extends JpaRepository<MenuItem, Integer> {

}
