package com.example.demo.serviceImpl;

import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import com.example.demo.dto.AuthRegisterDto;
import com.example.demo.dto.LoginUserDto;
import com.example.demo.entity.Role;
import com.example.demo.entity.Users;
import com.example.demo.jwt.CustomUserDetail;
import com.example.demo.repo.UserRepo;
import com.example.demo.serviceInter.AuthServiceInter;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthServiceImpl implements AuthServiceInter{
	
	
	 @Autowired
	private PasswordEncoder passwordEncoder;
	  
	  @Autowired
	 private UserRepo userRepo;

	  @Autowired
	 private CustomUserDetail jwtConfig;
	@Override
	public ResponseEntity<String> registerUser(AuthRegisterDto regDto) {
		
		if(!regDto.getPassword().equals(regDto.getConfirmPassword())){
			log.info("Not matched password ");
			return new ResponseEntity<String>("Password and confirm password not match", HttpStatusCode.valueOf(HttpStatus.SC_BAD_REQUEST));
					
		}
		
	boolean isRegisterUser=userRepo.existsByEmailIdOrMobileNumber( regDto.getEmailId().trim(),regDto.getMobileNumber().trim());

	
	
	
	if(isRegisterUser) {
		return new ResponseEntity<String>("Already Register user with this crendential",HttpStatusCode.valueOf(HttpStatus.SC_BAD_REQUEST));
	}
		Users userDto=new Users();
		
		userDto.setEmailId(regDto.getEmailId().trim());
		userDto.setName(regDto.getName().trim());
		userDto.setAddress(regDto.getAddress().trim());
		userDto.setPassword(passwordEncoder.encode(regDto.getPassword()));
		userDto.setMobileNumber(regDto.getMobileNumber());
		userDto.setRole(Role.CUSTOMER);
		
		
	Users savedUser=userRepo.save(userDto);
	return new ResponseEntity<String>("Register User !!!", HttpStatusCode.valueOf(HttpStatus.SC_CREATED));
	}

	@Override
	public ResponseEntity<String> loginUser(LoginUserDto dto) {
		// TODO Auto-generated method stub
		
		
		if(dto.getUsername().trim()==null || dto.getPassword().trim()==null) {
			return new ResponseEntity<String>("Bad Request, must fill all crendential ", HttpStatusCode.valueOf(HttpStatus.SC_BAD_REQUEST));
		}
		
		
		 jwtConfig.loadUserByUsername(null)
		
		
	}

}
