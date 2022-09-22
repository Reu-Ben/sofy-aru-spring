package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ThirdPartyDTO;

import lombok.Data;

@Data
public class ThirdPartyResponse {

	private Long id;

	private String companyName;

	private Long companyId;

	private String notes;

	private String cost;

	public ThirdPartyResponse(ThirdPartyDTO dto) {
		id = dto.getId();
		companyName = dto.getParty().getName();
		notes = dto.getNotes();
		cost = dto.getCost();
		companyId = dto.getParty().getId();
	}
}
