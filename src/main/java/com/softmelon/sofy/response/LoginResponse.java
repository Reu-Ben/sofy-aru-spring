package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class LoginResponse {

	private String token;
	
	public LoginResponse(String jwt) {
		token = jwt;
	}
}
