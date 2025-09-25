package com.example.demo.servicesimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SigninDto;
import com.example.demo.dto.SignupDto;
import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.services.UserServices;

@Service
public class UserServicesImpl implements UserServices {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
	public User saveAppUser(UserDto userDto) {
		
		User user = new User();
		
		user.setUserName(userDto.getUserName());
		user.setEmail(userDto.getEmail());
	    user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		user.setMobileNumber(userDto.getMobileNumber());
		user.setGender(userDto.getGender());
		
		
		try {
			return userRepository.save(user);
		} catch (Exception e) {
			return null;
		}
		
	}

	@Override
	public List<User> getAllUser() {
		return userRepository.findAll();
	}

	@Override
	public boolean deleteUser(Long id) {

        if(userRepository.existsById(id)) {
        	userRepository.deleteById(id);
        	
        	return true;
        }
		return false;
		
	}


}
