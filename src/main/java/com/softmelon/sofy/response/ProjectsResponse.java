package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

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

	private String thirdPartyCosts;

	public ProjectsResponse(ProjectDTO project) {
		description = project.getDescription();
		projectManager = new ProjectManagerResponse(project.getProjectManager());

		timeLine = project.getTimeLine().stream().map(timeLine -> new ProjectTimeLineResponse(timeLine))
				.collect(Collectors.toList());
		state = true;
	}
}