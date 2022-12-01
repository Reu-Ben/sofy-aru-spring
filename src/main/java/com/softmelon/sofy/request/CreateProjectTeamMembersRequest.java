package com.softmelon.sofy.request;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class CreateProjectTeamMembersRequest {

	private List<Long> userIds;
	
	private Date date;
	
	private Long stateId;
}
