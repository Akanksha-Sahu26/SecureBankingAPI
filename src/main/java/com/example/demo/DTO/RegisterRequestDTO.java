package com.example.demo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterRequestDTO {
	@NotNull(message = "Email is required")
	@Email
	private String email;
	@NotNull(message = "Password is required")
	@Size(min=8,message = "Password must be atleast 8 characters long")
	private String pwd;
	@NotNull(message = "Balance is required")
	@Min(value = 0, message = "Balance cannot be negative")
	private double balance;
	
	
	

}
