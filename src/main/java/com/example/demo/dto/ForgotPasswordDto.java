package com.example.demo.dto;

import lombok.Data;

@Data
public class ForgotPasswordDto {

	private String userName;
	private String newPassword;
	private String confirmPassword;
		
}
