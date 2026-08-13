package com.example.demo.dto;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRegisterDto {
	
	//optional
	private String emailId;
	@NotBlank(message = "must enter name")
	private String name;
	@NotBlank(message = "password must have atleast 8 characters ")
	private String password;
	@NotBlank(message = "confirm password must matches password ")
	private String confirmPassword;
	@NotBlank(message = "must enter mobile number")
	private String mobileNumber;
	@NotBlank(message = "must enter address")
	private String address;

}
