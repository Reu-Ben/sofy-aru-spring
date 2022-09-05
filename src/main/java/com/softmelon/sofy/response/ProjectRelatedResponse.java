package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;
@Data
public class ProjectRelatedResponse {
	
	private Long id;
	
	private String name;
	
	public ProjectRelatedResponse(ProjectDTO project) {
		
		id = project.getId();
		
		name = project.getName();
	
	}

}
