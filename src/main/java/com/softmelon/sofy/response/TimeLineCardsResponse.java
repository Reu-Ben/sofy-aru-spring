package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class TimeLineCardsResponse {

	private Long id;

	private ListOfProjectsResponse project;

	private String activityType;

	private String candidate;
	
	private Long candidateId;

	private String collaborator;

	private String date;

	private Boolean invoiced;

	private String time;

	private String details;

	public TimeLineCardsResponse(ProjectTimeLineDTO dto) {
		id = dto.getId();
		project = new ListOfProjectsResponse(dto.getProject());
		candidateId = dto.getCandidate().getId();
		candidate = dto.getCandidate().getName() + " " + dto.getCandidate().getSurname();
		collaborator = dto.getCollaborator().getName() + " " + dto.getCollaborator().getSurname();
		date = dto.getDate().toString().substring(0, 10);
		details = dto.getDetails();
		time = dto.getHours() + "H" + dto.getMins() + "MINS";
		activityType = dto.getActivityType().getBusinessLine();
		invoiced = dto.getInvoiced();
	}
}
