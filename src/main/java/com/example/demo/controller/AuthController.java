package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.serviceimpl.JWTService;
import com.example.demo.serviceimpl.MyUserDetailService;

public class AuthController {
	
	@Autowired
    private JWTService jwtService;
	
	@Autowired
	ApplicationContext appContext;

    @PostMapping("/refresh")
    public ResponseEntity<String> refreshToken(@RequestBody String refreshToken) {
        try {
            String username = jwtService.extractUsername(refreshToken);
            System.out.println("refreshtoken " + username);
            UserDetails userDetails = appContext.getBean(MyUserDetailService.class).loadUserByUsername(username);

            if (username != null && jwtService.validateToken(refreshToken, userDetails)) {
                // Generate new access token
                String newAccessToken = jwtService.generateToken(username);
                return ResponseEntity.ok(newAccessToken);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid refresh token");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error refreshing token");
        }
    }

}
