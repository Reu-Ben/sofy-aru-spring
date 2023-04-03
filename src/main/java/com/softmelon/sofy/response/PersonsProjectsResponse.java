package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class PersonsProjectsResponse {

	private Long id;

	private String name;

	private String description;

	private String code;

	private String startDate;

	private String endDate;

	private Boolean isActive;

	private String businessLine;

	private String projectManager;

	private String referee;

	private String date;

	private String state;

	private Long candidatedProjectsId;

	public PersonsProjectsResponse(ProjectDTO dto) {
		id = dto.getId();
		name = dto.getName();
		if (dto.getStartDate() != null) {
			startDate = dto.getStartDate().toString().substring(0, 10);
		}

		if (dto.getEndDate() != null) {
			endDate = dto.getEndDate().toString().substring(0, 10);
		}
		isActive = dto.getIsActive();
		projectManager = dto.getProjectManager().getName() + " " + dto.getProjectManager().getSurname();
		referee = dto.getInvoiceReferee();
		code = dto.getProjectId();
		if (dto.getBusinessline() != null) {
			businessLine = dto.getBusinessline().getType();
		}
	}

	public PersonsProjectsResponse(ProjectDTO dto, String state, Long candidatedProjectsId, String date) {
		id = dto.getId();
		name = dto.getName();
		if (dto.getStartDate() != null) {
			startDate = dto.getStartDate().toString().substring(0, 10);
		}

		if (dto.getEndDate() != null) {
			endDate = dto.getEndDate().toString().substring(0, 10);
		}
		isActive = dto.getIsActive();
		projectManager = dto.getProjectManager().getName() + " " + dto.getProjectManager().getSurname();
		referee = dto.getInvoiceReferee();
		this.candidatedProjectsId = candidatedProjectsId;
		this.state = state;
		this.date = date.substring(0, 10);
		code = dto.getProjectId();
		if (dto.getBusinessline() != null) {
			businessLine = dto.getBusinessline().getType();
		}
	}
}
