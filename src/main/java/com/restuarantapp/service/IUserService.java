package com.restuarantapp.service;

import java.nio.file.attribute.UserDefinedFileAttributeView;
import java.util.List;

import com.restuarantapp.model.Cuisine;
import com.restuarantapp.model.CuisineRequest;
import com.restuarantapp.model.UserDto;

public interface IUserService {

	void createUser(UserDto userDto );
	
	void updateUser(UserDto userDto);
	
	void deleteUser(Integer userId);
	
	List<UserDto> getAllUsers();
	
}
