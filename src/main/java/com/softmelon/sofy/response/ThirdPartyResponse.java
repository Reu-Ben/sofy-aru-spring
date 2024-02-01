package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ThirdPartyDTO;

import lombok.Data;

@Data
public class ThirdPartyResponse {

	private Long id;

	private String companyName;

	private String notes;

	private String cost;

	private Long thirdPartyId;

	public ThirdPartyResponse(ThirdPartyDTO dto) {
		companyName = dto.getParty().getName();
		notes = dto.getNotes();
		cost = dto.getCost() != null ? dto.getCost().toString() : "0.00";
		id = dto.getParty().getId();
		thirdPartyId = dto.getId();
	}
}
