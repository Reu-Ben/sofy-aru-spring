package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data	
public class ProjectTeamMembersResponse {

	private Long id;

	private String fullName;

	public ProjectTeamMembersResponse(UserDTO dto) {
		id = dto.getId();
		fullName = dto.getName() + " " + dto.getSurname();
	}
}
