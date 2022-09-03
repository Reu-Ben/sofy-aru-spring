package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class UserRolesResponse {

	private String role;

	public UserRolesResponse(String role) {
		this.role = role;
	}
}
