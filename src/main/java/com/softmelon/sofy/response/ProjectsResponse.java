package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.ProjectDTO;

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
	
	public ProjectsResponse(ProjectDTO project) {
		System.out.println(project.getCompany());
		//company.setId(project.getCompany().getId());
		
	}
	
}
