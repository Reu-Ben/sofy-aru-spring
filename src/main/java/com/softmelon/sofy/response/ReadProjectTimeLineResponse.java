package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.List;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class ReadProjectTimeLineResponse {

	private List<ListOfProjectsResponse> projectId = new ArrayList<>();

	private List<PersonNameResponse> candidateId = new ArrayList<>();

	private List<BusinessLinesChildResponse> businessLineId = new ArrayList<>();

	private String date;

	private Float hours;

	private Float mins;

	private String activityDetails;

	private Long pId;

	private String collaborator;
	
	private Long activityId;

	public ReadProjectTimeLineResponse(ProjectTimeLineDTO dto) {
		projectId.add(new ListOfProjectsResponse(dto.getProject()));
		pId = dto.getProject().getId();
		if (dto.getCandidate() != null) {
			candidateId.add(new PersonNameResponse(dto.getCandidate()));
		}
		if (dto.getActivityType() != null) {
			businessLineId.add(new BusinessLinesChildResponse(dto.getActivityType()));
			dto.getActivityType().getId();			
		}
		if (dto.getDate() != null) {
			date = dto.getDate().toString().substring(0, 10);

		}
		hours = dto.getHours();
		mins = dto.getOrigionalMins();
		activityDetails = dto.getDetails();
		collaborator = dto.getCollaborator().getName() + " " + dto.getCollaborator().getSurname();
	}

}
