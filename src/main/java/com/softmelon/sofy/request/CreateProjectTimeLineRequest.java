package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class CreateProjectTimeLineRequest {

	private Long projectId;

	private Long candidateId;

	private Long collaboratorId;

	private Long businessLineId;

	private Date date;

	private Integer hours;

	private Integer mins;
	
	private String activityDetails;
}
