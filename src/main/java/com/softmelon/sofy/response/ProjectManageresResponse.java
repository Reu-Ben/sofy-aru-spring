package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class ProjectManageresResponse {

	private Long id;

	private String fullName;

	public ProjectManageresResponse(UserDTO user) {
		id  = user.getId();
		fullName = user.getName() + " " + user.getSurname();
	}
}
