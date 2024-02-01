package com.softmelon.sofy.response;

import java.util.Optional;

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
		cost = Optional.of(dto.getCost()).toString();
		id = dto.getParty().getId();
		thirdPartyId = dto.getId();
	}
}
