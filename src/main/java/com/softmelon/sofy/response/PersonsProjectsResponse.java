package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class PersonsProjectsResponse {

	private Long id;

	private String name;

	private String description;

	private String startDate;

	private String endDate;

	private Boolean isActive;

	private String projectManager;
	
	private String referee;
	
	private String state;
	
	private Long candidatedProjectsId;

	public PersonsProjectsResponse(ProjectDTO dto) {
		id = dto.getId();
		name = dto.getName();
		description = dto.getDescription();
		startDate = dto.getStartDate().toString().substring(0, 10);
		endDate = dto.getEndDate().toString().substring(0, 10);
		isActive = dto.getIsActive();
		projectManager = dto.getProjectManager().getName() + " " + dto.getProjectManager().getSurname();
		referee =dto.getInvoiceReferee();
	}
	
	public PersonsProjectsResponse(ProjectDTO dto, String state, Long candidatedProjectsId) {
		id = dto.getId();
		name = dto.getName();
		description = dto.getDescription();
		startDate = dto.getStartDate().toString().substring(0, 10);
		endDate = dto.getEndDate().toString().substring(0, 10);
		isActive = dto.getIsActive();
		projectManager = dto.getProjectManager().getName() + " " + dto.getProjectManager().getSurname();
		referee =dto.getInvoiceReferee();
		this.candidatedProjectsId = candidatedProjectsId;
		this.state = state;
	}
}
