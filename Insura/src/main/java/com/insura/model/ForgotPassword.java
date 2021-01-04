package com.insura.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.stereotype.Component;

@Component
public class ForgotPassword {
	
	@NotNull
	@Email(message = "Please enter a valid email")
	@Size(min = 6, max = 50, message = "email must be between 6 to 50 characters")
	private String email;

	public ForgotPassword(
			@NotNull @Email(message = "Please enter a valid email") @Size(min = 6, max = 50, message = "email must be between 6 to 50 characters") String email) {
		super();
		this.email = email;
	}

	public ForgotPassword() {
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "ForgotPassword [email=" + email + "]";
	}
	
	
	
	
}
