package com.softmelon.sofy.request;

import java.util.Date;

import org.springframework.lang.Nullable;

import lombok.Data;

@Data
public class CreateProjectTimeLineRequest {

	private Long projectId;

	@Nullable
	private Long candidateId;

	private Long collaboratorId;

	private Long businessLineId;

	private Date date;

	private Float hours;

	private Float mins;

	private String activityDetails;
}
