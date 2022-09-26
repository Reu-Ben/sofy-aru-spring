package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class ProjectCreatedResponse {

	private Long id;

	public ProjectCreatedResponse(Long id) {
		this.id = id;
	}
}
