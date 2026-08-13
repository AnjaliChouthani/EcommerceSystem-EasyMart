package com.example.demo.serviceInter;

import org.springframework.http.ResponseEntity;


import com.example.demo.dto.AuthRegisterDto;
import com.example.demo.dto.LoginUserDto;

public interface AuthServiceInter {
	
	
	public ResponseEntity<String>registerUser(AuthRegisterDto regDto);

	public ResponseEntity<String> loginUser(LoginUserDto dto);

}
