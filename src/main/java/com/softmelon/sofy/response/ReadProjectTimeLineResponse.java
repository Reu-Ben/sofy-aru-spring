package com.softmelon.sofy.response;

import java.text.DecimalFormat;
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

	private String centMins;

	private String time;

	private String timeV2;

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
		if (dto.getOrigionalMins() != null) {
			centMins = dto.getOrigionalMins().toString();
		}
		hours = dto.getHours();
		mins = dto.getOrigionalMins();
		activityDetails = dto.getDetails();
		collaborator = dto.getCollaborator().getName() + " " + dto.getCollaborator().getSurname();

		if (dto.getHours() != null && dto.getMins() != null) {
			time = dto.getHours() + "H" + dto.getMins() + "MINS";
			DecimalFormat df = new DecimalFormat("0.00");
			timeV2 = df.format(dto.getHours() + (dto.getOrigionalMins() / 60));
		}

	}

}
