package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.serviceinf.UserServiceInf;

@Service
public class UserServiceImpl implements UserServiceInf{
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JWTService jwtService;
	
	private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);

	@Override
	public boolean addUser(User user) {
		
		Optional<User> foundUser = userRepo.findById(user.getUserId());
		
		if(foundUser.isEmpty()) {
			
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			userRepo.save(user);
			return true;
		}
		return false;
	}

	@Override
	public String login(User user) {
		
		Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(),  user.getPassword()));
		
		if(authentication.isAuthenticated()) {
			System.out.println(jwtService.generateToken(user.getUserName()));
			return jwtService.generateToken(user.getUserName());
		}
		return "Invalid Login";
	}
	
	

}
