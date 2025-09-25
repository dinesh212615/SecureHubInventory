package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.services.UserServices;
import com.example.demo.util.JwtUtil;
import com.example.demo.util.ResponseUtil;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserServices userServices;
	
	 @Autowired
	    private JwtUtil jwtUtil;
	
	  @PostMapping("/save")
	    public ResponseEntity<Map<String,Object>> saveAppUser(@RequestBody UserDto userDto){
	        User user = userServices.saveAppUser(userDto);

	        if(user != null) {
	            return ResponseUtil.frameResponse("User Added Successfully", HttpStatus.OK);
	        }

	        return ResponseUtil.frameResponse("User Added Failed", HttpStatus.BAD_REQUEST);
	    }
	
//	@PostMapping("/save")
//	public ResponseEntity<Map<String,Object>> saveAppUser(@RequestBody UserDto userDto){
//		
//		User user = userServices.saveAppUser(userDto);
//		
//		if(user!=null) {
//			return ResponseUtil.frameResponse("User Added Successfully", HttpStatus.OK);
//		}
//		
//		return ResponseUtil.frameResponse("User Added Failed", HttpStatus.BAD_REQUEST);	
//	}
//	
//	@GetMapping("get")
//	public ResponseEntity<Map<String,Object>> getAllUser(){
//		
//		return ResponseUtil.frameResponse("User Retrieved Successfully", HttpStatus.OK,userServices.getAllUser());
//		
//	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String,Object>> deleteUser(@PathVariable Long id){
		
		boolean isDeleted = userServices.deleteUser(id);
		
		if(isDeleted ) {
			return ResponseUtil.frameResponse("User Deleted Successfully", HttpStatus.OK);	
		}
		return ResponseUtil.frameResponse("User Not Found", HttpStatus.BAD_REQUEST);	

		
	}
	
	
	    @GetMapping("/getProfile")
	    public ResponseEntity<Map<String,Object>> getProfile() {
	        // Example secured endpoint
	    	
	        return ResponseUtil.frameResponse("This is a secured profile endpoint", HttpStatus.OK,userServices.getAllUser());
	    }

}
