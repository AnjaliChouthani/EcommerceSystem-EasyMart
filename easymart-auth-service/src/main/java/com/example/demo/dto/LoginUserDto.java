package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginUserDto {
	
	
	@NotBlank(message="must enter username")
	private String username;
	@NotBlank(message = "must enter password")
	private String password;

}
