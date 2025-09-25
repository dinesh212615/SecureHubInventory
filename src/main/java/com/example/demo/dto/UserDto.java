package com.example.demo.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class UserDto {


	private String userName;
	
	private String email;
	
	private String password;
	
	private String mobileNumber;
	
	private String gender;
	
	
}
