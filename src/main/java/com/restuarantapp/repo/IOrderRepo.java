package com.restuarantapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restuarantapp.model.Order;
import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.User;

public interface IOrderRepo extends JpaRepository<Order, Integer> {

}
