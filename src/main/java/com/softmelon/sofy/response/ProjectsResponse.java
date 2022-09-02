package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectsResponse {

	private CompanyListResponse company;

	private ProjectTypeResponse type; // TO review

	private String description;

	private ProjectManagerResponse projectManager;

	private Boolean state;

	private List<CandidateResponse> candidates;

	private List<ProjectTimeLineResponse> timeLine;

	private String thirdPartyCosts;

	public ProjectsResponse(ProjectDTO project) {
		company = new CompanyListResponse(project.getCompany());
		description = project.getDescription();
		projectManager = new ProjectManagerResponse(project.getProjectManager());
		candidates = project.getCandidates().stream().map(candidate -> new CandidateResponse(candidate))
				.collect(Collectors.toList());
		timeLine = project.getTimeLine().stream().map(timeLine -> new ProjectTimeLineResponse(timeLine))
				.collect(Collectors.toList());
		thirdPartyCosts = project.getThirdPartyCosts();
		state = true;
		System.out.println("The type of project is : " + project.getMandate());
		// type = new ProjectTypeResponse(project.getTimeLine())
	}

}
