package com.insura.model;

import org.springframework.stereotype.Component;

@Component
public class UserDetails {

	public UserDetails() {
		// TODO Auto-generated constructor stub
	}

	private String Firstname;
	private String Lastname;
	private String Email;
	private String Token;

	public UserDetails(String firstname, String lastname, String email, String token) {
		super();
		Firstname = firstname;
		Lastname = lastname;
		Email = email;
		Token = token;
	}

	public String getFirstname() {
		return Firstname;
	}

	public void setFirstname(String firstname) {
		Firstname = firstname;
	}

	public String getLastname() {
		return Lastname;
	}

	public void setLastname(String lastname) {
		Lastname = lastname;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getToken() {
		return Token;
	}

	public void setToken(String token) {
		Token = token;
	}

	@Override
	public String toString() {
		return "UserDetails [Firstname=" + Firstname + ", Lastname=" + Lastname + ", Email=" + Email + ", Token="
				+ Token + "]";
	}

}
