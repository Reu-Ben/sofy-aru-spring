package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CandidateDTO;

import lombok.Data;

@Data
public class CandidateResponse {

	private Long id;

	private String name;

	private String surname;

	public CandidateResponse(CandidateDTO candidate) {
		this.id = candidate.getId();
		this.name = candidate.getName();
		this.surname = candidate.getSurname();
	}

}
