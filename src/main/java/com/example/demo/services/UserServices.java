package com.example.demo.services;

import java.util.List;

import com.example.demo.dto.SigninDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.dto.SigninDto;

public interface UserServices {

	public User saveAppUser(UserDto userDto);
	
	public List<User> getAllUser();
	
	public boolean deleteUser(Long id);
	

}
