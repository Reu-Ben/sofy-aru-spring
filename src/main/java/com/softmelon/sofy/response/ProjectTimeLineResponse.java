package com.softmelon.sofy.response;

import java.util.Date;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class ProjectTimeLineResponse {

	private Long id;

	private CandidateResponse candidate;

	private ActivityTypeResponse activity;

	private Date date;

	private String hours;

	private String mins;

	private String details;

	public ProjectTimeLineResponse(ProjectTimeLineDTO timeLine) {
		id = timeLine.getId();
		candidate = new CandidateResponse(timeLine.getCandidate());
		activity = new ActivityTypeResponse(timeLine.getActivityType());
		date = timeLine.getDate();
		hours = timeLine.getHours();
		mins = timeLine.getMins();
		details = timeLine.getActivityDetails();
	}
}
