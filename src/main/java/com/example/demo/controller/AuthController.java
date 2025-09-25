package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SigninDto;
import com.example.demo.services.SigninService;
import com.example.demo.util.JwtUtil;
import com.example.demo.util.ResponseUtil;



@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	SigninService signinService;
	
	
	
//	@PostMapping("/signin")
//	public Map<String, Object> signin(@RequestBody SigninDTO signinDTO) { // request-> it take body content
//		System.out.println(signinDTO.toString());
//		try {
//			usersServices.signinUser(signinDTO);
//			return ResponseUtil.frameResponse("Login Successfully", HttpStatus.OK);
//		} catch (RuntimeException e) {
//			return ResponseUtil.frameResponse("Invalid email or password", HttpStatus.UNAUTHORIZED);
//		}
//	}
//	
//	@PostMapping("/signin")
//	public ResponseEntity<Map<String,Object>> signin(@RequestBody SigninDto signinDto){
//		
//		
//		try {
//              signinService.signinUser(signinDto);
//              return ResponseUtil.frameResponse("Login Successfully", HttpStatus.OK);
//		}catch(RuntimeException e ) {
//            return ResponseUtil.frameResponse("invalid email or password", HttpStatus.UNAUTHORIZED);
//
//		}
//		
//		
//	}
	
	
	

    @PostMapping("/signin")
    public ResponseEntity<Map<String,Object>> signin(@RequestBody SigninDto signinDto){

        try {
            // Get JWT token
            String token = signinService.signinUser(signinDto);

            Map<String,Object> response = new HashMap<>();
            response.put("message", "Login Successfully");
            response.put("token", token);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch(RuntimeException e) {
            return ResponseUtil.frameResponse("Invalid email or password", HttpStatus.UNAUTHORIZED);
        }
    }
	
}
