package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectCardsResponse {

	private Long id;

	private String projectId;

	private String ownerName;

	private String projectName;

	private String description;

	private Integer numberOfCandidates;

	private Integer thirdParties;

	private String projectManager;

	private Boolean isActive;

	private String state;

	private String startDate;

	private String projectType;

	public ProjectCardsResponse(ProjectDTO project, String ownerName) {
		id = project.getId();
		projectId = project.getProjectId();
		startDate = project.getStartDate().toGMTString();
		projectType = project.getBusinessline().getType();

		this.ownerName = ownerName;
		projectName = project.getName();
		description = project.getDescription();
		numberOfCandidates = project.getCandidates().size();
		isActive = project.getIsActive();
		// thirdParties = project.getThirdParties().size();
		state = project.getState().toString();
		projectManager = project.getProjectManager().getName() + " " + project.getProjectManager().getSurname();
	}
}
