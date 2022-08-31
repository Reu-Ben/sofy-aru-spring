package com.softmelon.sofy.response;

import java.util.List;

import lombok.Data;

@Data
public class ProjectsResponse {

	private CompanyListResponse company;
	
	private ProjectTypeResponse type;
	
	private String description;
	
	private ProjectManagerResponse projectManager;
	
	private Boolean state;
	
	private List<CandidateResponse> candidates;
	
	private List<ProjectTimeLineResponse> timeLine;
	
	private List<ThirdPartyCostResponse> thirdPartyCosts;
	
}
