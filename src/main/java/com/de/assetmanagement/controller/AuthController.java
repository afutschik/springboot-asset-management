package com.de.assetmanagement.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.de.assetmanagement.dto.LoginRequestDto;
import com.de.assetmanagement.dto.LoginResponseDto;
import com.de.assetmanagement.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(
            JwtService jwtService) {

        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDto login(
            @RequestBody
            LoginRequestDto request) {

    	if ("andreas".equals(request.username())
    	        && "secret".equals(request.password())) {

    	    return new LoginResponseDto(
    	            jwtService.generateToken(
    	                    request.username(),
    	                    "ADMIN"));
    	}
  
    	if ("guest".equals(request.username())
    	        && "guest".equals(request.password())) {

    	    return new LoginResponseDto(
    	            jwtService.generateToken(
    	                    request.username(),
    	                    "USER"));
    	}
    	
        throw new RuntimeException(
                "Invalid credentials");
    }
}