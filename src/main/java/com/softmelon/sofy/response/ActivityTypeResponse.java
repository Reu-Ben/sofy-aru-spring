package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectActivityTypeDTO;

import lombok.Data;

@Data
public class ActivityTypeResponse {

	private Long id;

	private String activity;

	public ActivityTypeResponse(ProjectActivityTypeDTO type) {
		id = type.getId();
		activity = type.getActivity();
	}
}
