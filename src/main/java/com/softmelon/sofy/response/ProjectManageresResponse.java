package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.UserDTO;
import lombok.Data;

@Data
public class ProjectManageresResponse {

	private Long id;

	private String fullName;

	private String initials;

	public ProjectManageresResponse(UserDTO user) {
		id = user.getId();
		fullName = user.getSurname() + " " + user.getName();
		initials = user.getInitials();
	}
}