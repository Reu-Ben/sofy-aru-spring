package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.TeamMemberDTO;

import lombok.Data;

@Data
public class ReadProjectTeamMembersResponseV1 {

	private Long teamObjectId;

	private String memberName;

	private Long userId;

	private String cost;

	public ReadProjectTeamMembersResponseV1(TeamMemberDTO dto) {
		userId = dto.getMember().getId();
		cost = dto.getCost();
		memberName = dto.getMember().getSurname() + " " + dto.getMember().getName();
	}
}
