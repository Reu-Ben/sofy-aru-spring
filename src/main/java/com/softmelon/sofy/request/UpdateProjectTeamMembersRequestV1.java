package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class UpdateProjectTeamMembersRequestV1 {

	private Long id;

	private Long userId;

	private String cost;
}
