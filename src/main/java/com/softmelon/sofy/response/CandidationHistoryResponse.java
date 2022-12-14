package com.softmelon.sofy.response;

import com.softmelon.sofy.model.CandidationStateHistoryDTO;

import lombok.Data;

@Data
public class CandidationHistoryResponse {

	private String date;

	private String state;

	public CandidationHistoryResponse(CandidationStateHistoryDTO dto) {
		date = dto.getDate();
		state = dto.getState();
	}

}
