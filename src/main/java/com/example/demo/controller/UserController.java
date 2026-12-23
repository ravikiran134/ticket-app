package com.example.demo.controller;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.serviceinf.UserServiceInf;

@Controller
public class UserController {
	
	@Autowired
	UserServiceInf usersServiceInf;
	
	
	
	@PostMapping(value="/addUser")
	public boolean addUser(@RequestBody User user) {
		
		return usersServiceInf.addUser(user);
		
		
	}
	
//	@PostMapping("/login")
//	public String login(@RequestBody User user) {
//		System.out.println(user);
//		return usersServiceInf.login(user);
//	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody User user) {
	    System.out.println(user);  // Debugging the received user
	    String token = usersServiceInf.login(user);
	    
	    if (token != null) {
	        return ResponseEntity.ok(Collections.singletonMap("token", token));  // Returning the token in JSON format
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	    }
	}


}
