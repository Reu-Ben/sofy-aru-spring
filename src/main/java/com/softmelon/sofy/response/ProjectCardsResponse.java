package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectCardsResponse {

	private String companyName;

	private String projectName;

	private String description;

	private Integer numberOfCandidates;

	public ProjectCardsResponse(ProjectDTO project) {
		companyName = project.getCompany().getName();
		projectName = project.getName();
		description = project.getDescription();
		numberOfCandidates = project.getCandidates().size();
	}
}
