package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class ReadProjectTeamMembersResponseV1 {

	private Long teamObjectId;

	private String memberName;

	private Long userId;

	private String cost;

	public ReadProjectTeamMembersResponseV1(TeamMemberDTO dto) {
		userId = dto.getMember().getId();
		if (dto.getCost() == null || dto.getCost().isBlank()) {
			cost = "0.00";
		} else {
			cost = GenericUtils.swissRound((Float.parseFloat(dto.getCost())));
		}
		memberName = dto.getMember().getSurname() + " " + dto.getMember().getName();
	}
}
