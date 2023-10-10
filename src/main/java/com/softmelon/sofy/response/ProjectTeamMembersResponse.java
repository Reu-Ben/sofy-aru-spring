package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class ProjectTeamMembersResponse {

	private Long id;

	private String fullName;

	private String cost;

	public ProjectTeamMembersResponse(UserDTO dto) {
		id = dto.getId();
		fullName = dto.getName() + " " + dto.getSurname();
	}

	public ProjectTeamMembersResponse(TeamMemberDTO dto) {
		id = dto.getMember().getId();
		fullName = dto.getMember().getName() + " " + dto.getMember().getSurname();
		cost = GenericUtils.swissRound(Float.parseFloat(dto.getCost()));
	}
}
