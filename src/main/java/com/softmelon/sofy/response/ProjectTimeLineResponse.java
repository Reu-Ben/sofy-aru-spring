package com.softmelon.sofy.response;

import java.util.Date;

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
}
