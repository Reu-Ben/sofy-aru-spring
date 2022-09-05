package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ListOfProjectsResponse {

	private Long id;

	private String name;

	public ListOfProjectsResponse(ProjectDTO project) {
		id = project.getId();
		name = project.getName();
	}
}