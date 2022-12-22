package com.softmelon.sofy.request;

import org.springframework.lang.Nullable;

import lombok.Data;

@Data
public class CreateProjectTeamMembersRequestV1 {
	
	@Nullable
	private Long teamMemberId;
	
	private Long userId;

	private String cost;

}
