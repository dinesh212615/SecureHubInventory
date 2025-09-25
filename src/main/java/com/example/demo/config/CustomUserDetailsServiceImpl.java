package com.example.demo.config;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class CustomUserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

		return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(),
				Collections.emptyList() // Add user roles/authorities here
		);
	}

}


//
//import com.example.demo.model.User;
//import com.example.demo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CustomUserDetailsServiceImpl implements UserDetailsService {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
//        // try finding user by username or email
//        User user = userRepository.findByUserName(usernameOrEmail)
//                .orElse(userRepository.findByEmail(usernameOrEmail)
//                        .orElseThrow(() -> new UsernameNotFoundException("User not found: " + usernameOrEmail)));
//
//        // build a Spring Security user (UserDetails)
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getEmail())  // use email as unique identifier
//                .password(user.getPassword())   // encrypted password from DB
//                .authorities("ROLE_USER")       // set role(s) (can extend later)
//                .build();
//    }
//}
//








