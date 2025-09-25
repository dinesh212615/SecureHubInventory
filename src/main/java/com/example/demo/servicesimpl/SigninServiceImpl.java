package com.example.demo.servicesimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo.dto.SigninDto;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.services.SigninService;
import com.example.demo.util.JwtUtil;

@Service
public class SigninServiceImpl implements SigninService {

	
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	JwtUtil jwtUtil;

	@Override
	public String signinUser(SigninDto signinDto) {

		Optional<User> userOpt = userRepository.findByUserNameOrEmail(signinDto.getUserName(), signinDto.getUserName());

		if (userOpt.isEmpty()) {
			throw new RuntimeException("Invalid username/email or password");
		}
		
		 User user = userOpt.get();
		 
		 if (!passwordEncoder.matches(signinDto.getPassword(), user.getPassword())) {
		        throw new RuntimeException("Invalid password");
		    }

		 try {
			    return jwtUtil.generateToken(user.getEmail());
			} catch (Exception e) {
			    throw new RuntimeException("Token generation failed", e);
			}


    }
	
}
