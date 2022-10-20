package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonBelonginListDTO;

import lombok.Data;

@Data
public class BelongingListResponse {

	private Long id;

	private String name;

	public BelongingListResponse(PersonBelonginListDTO dto) {
		id = dto.getId();
		name = dto.getType();
	}
}
