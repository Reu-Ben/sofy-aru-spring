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

	private String collaborator;

	public ReadProjectTimeLineResponse(ProjectTimeLineDTO dto) {
		projectId.add(new ListOfProjectsResponse(dto.getProject()));
		candidateId.add(new PersonNameResponse(dto.getCandidate()));
		businessLineId.add(new BusinessLinesChildResponse(dto.getActivityType()));
		date = dto.getDate().toString().substring(0, 10);
		hours = dto.getHours();
		mins = dto.getMins() * 60 / 100;
		activityDetails = dto.getDetails();
		collaborator = dto.getCollaborator().getName() + " " + dto.getCollaborator().getSurname();

		System.out.println("MIBS :" + mins + " dto :" + dto.getMins());
	}

}
