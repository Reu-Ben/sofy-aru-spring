package com.softmelon.sofy.response;

import com.softmelon.sofy.model.ProjectActivityType;

import lombok.Data;

@Data
public class ProjectTypeResponse {

	private Long id;

	private String type;

	public ProjectTypeResponse(ProjectActivityType type) {
		id = type.getId();
		this.type = type.getActivity();
	}
}
