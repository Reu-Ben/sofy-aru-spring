package com.softmelon.sofy.request;

import java.util.List;

import lombok.Data;

@Data
public class CreateProjectTeamMembersRequest {

	private List<Long> userIds;
}
