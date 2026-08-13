package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthRegisterDto;
import com.example.demo.dto.LoginUserDto;
import com.example.demo.serviceInter.AuthServiceInter;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	
	private AuthServiceInter authService;
	
	AuthController(AuthServiceInter authService){
		this.authService=authService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@Valid @RequestBody AuthRegisterDto regDto){
		return authService.registerUser(regDto);
	}
	
	
	@GetMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody LoginUserDto dto){
		return authService.loginUser(dto);
	}

}
