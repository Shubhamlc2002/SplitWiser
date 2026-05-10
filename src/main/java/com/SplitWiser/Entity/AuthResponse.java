package com.SplitWiser.Entity;

public class AuthResponse {
	 private String jwtToken;

	 public AuthResponse() {
		 
	 }
	public AuthResponse(String jwtToken) {
		super();
		this.jwtToken = jwtToken;
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}
	 
}

