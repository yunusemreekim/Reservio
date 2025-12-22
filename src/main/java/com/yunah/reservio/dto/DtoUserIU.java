package com.yunah.reservio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoUserIU {
	
	@NotBlank(message="Email is required")
	@Email(message="Please provide a valid address")
	private String email;
	
	@NotBlank(message="First name is required")
	private String firstName;
	
	@NotBlank(message="Last name is required")
	private String lastName;
	
	@NotBlank(message="Password is required")
	private String password;

	@NotBlank(message="Role is required")
	private String role;
}