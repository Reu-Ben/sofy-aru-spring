package com.softmelon.sofy.response;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.model.CandidationStateHistoryDTO;

import lombok.Data;

@Data
public class CandidatedProjectResponse {

	private Long id;

	private String date;

	private String candidateName;
		
	private String notes;

	private List<CandidationStateResponse> state;

	private List<CandidationHistoryResponse> history;

	public CandidatedProjectResponse(CandidatedProjectsDTO projectsDTO, List<CandidationStateHistoryDTO> history) {
		this.id = projectsDTO.getId();
		candidateName = projectsDTO.getCandidate().getName() + " " +projectsDTO.getCandidate().getSurname();
 		this.date = projectsDTO.getDate().toString();
		this.notes = projectsDTO.getNotes();
		this.state = Arrays.asList(new CandidationStateResponse(projectsDTO.getState()));
		if (!history.isEmpty())
			this.history = history.stream().map(h -> new CandidationHistoryResponse(h)).collect(Collectors.toList());
	}
}
