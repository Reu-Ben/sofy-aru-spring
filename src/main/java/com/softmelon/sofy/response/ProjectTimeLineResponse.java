package com.softmelon.sofy.response;

import java.util.Date;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class ProjectTimeLineResponse {

	private Long id;

	private Date date;

	private String hours;

	private String mins;

	private String details;

	public ProjectTimeLineResponse(ProjectTimeLineDTO timeLine) {
		id = timeLine.getId();
		date = timeLine.getDate();
		hours = String.valueOf(timeLine.getHours());
		mins = String.valueOf(timeLine.getMins());
		details = timeLine.getDetails();
	}
}
