package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonBelonginListDTO;

import lombok.Data;

@Data
public class BelongingListResponseV2 {

	private Long id;

	private String name;

	public BelongingListResponseV2(PersonBelonginListDTO dto) {
		id = dto.getId();
		name = dto.getType();
	}
}
