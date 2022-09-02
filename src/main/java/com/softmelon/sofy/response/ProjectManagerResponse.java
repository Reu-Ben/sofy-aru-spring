package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class ProjectManagerResponse {

	private Long id;

	private String name;

	private String surname;

	public ProjectManagerResponse(UserDTO user) {
		id = user.getId();
		name = user.getName();
		surname = user.getSurname();
	}
}
