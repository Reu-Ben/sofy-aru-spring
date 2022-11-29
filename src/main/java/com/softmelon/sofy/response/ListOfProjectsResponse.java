package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ListOfProjectsResponse {

	private Long id;

	private String name;

	private Boolean isActive;

	public ListOfProjectsResponse(ProjectDTO project) {
		id = project.getId();
		name = project.getName();
		isActive = project.getIsActive();
	}
}