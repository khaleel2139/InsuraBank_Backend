package com.insura.model;

import org.springframework.stereotype.Component;

@Component
public class TokenData {
	
	private String token;
	
	public TokenData() {
	}
	
	public TokenData(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	@Override
	public String toString() {
		return "TokenData [token=" + token + "]";
	}

	
	
}
