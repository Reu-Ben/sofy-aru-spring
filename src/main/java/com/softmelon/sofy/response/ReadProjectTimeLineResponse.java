package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class ReadProjectTimeLineResponse {

	private List<ListOfProjectsResponse> projectId = new ArrayList<>();

	private List<PersonNameResponse> candidateId = new ArrayList<>();

	private List<BusinessLinesChildResponse> businessLineId = new ArrayList<>();

	private String date;

	private Integer hours;

	private Integer mins;

	private String activityDetails;

	public ReadProjectTimeLineResponse(ProjectTimeLineDTO dto) {
		projectId.add(new ListOfProjectsResponse(dto.getProject()));
		candidateId.add(new PersonNameResponse(dto.getCandidate()));
		businessLineId.add(new BusinessLinesChildResponse(dto.getActivityType()));
		date = dto.getDate().toString().substring(0,10);
		hours = dto.getHours();
		mins = dto.getMins();
		activityDetails = dto.getDetails();
	}

}
