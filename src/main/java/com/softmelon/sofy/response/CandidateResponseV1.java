package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;

import lombok.Data;

@Data
public class CandidateResponseV1 {

	private Long id;

	private String fullName;

	private Long candidateId;

	private String state;

	private String date;

	public CandidateResponseV1(CandidatedProjectsDTO dto) {
		id = dto.getId();
		fullName = dto.getCandidate().getName() + " " + dto.getCandidate().getSurname();
		candidateId = dto.getCandidate().getId();
		date = dto.getDate().toString().substring(0, 10);
		if (dto.getState() != null) {
			state = dto.getState().getState();
		}
	}

}
