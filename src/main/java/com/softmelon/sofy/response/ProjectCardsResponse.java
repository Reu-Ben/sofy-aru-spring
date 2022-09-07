package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectCardsResponse {

	private String companyName;

	private String projectName;

	private String description;

	private Integer numberOfCandidates;

	private Integer timeFrames;

	private String projectManager;

	private String state;

	public ProjectCardsResponse(ProjectDTO project) {
		companyName = project.getCompany().getName();
		projectName = project.getName();
		description = project.getDescription();
		numberOfCandidates = project.getCandidates().size();
		state = project.getState().toString();
		projectManager = project.getProjectManager().getName() + " " + project.getProjectManager().getSurname();
	}
}
