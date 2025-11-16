package com.restuarantapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restuarantapp.model.Restaurant;
import com.restuarantapp.model.User;

public interface IUserRepo extends JpaRepository<User, Integer> {

}
