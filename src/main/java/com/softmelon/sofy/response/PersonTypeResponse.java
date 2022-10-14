package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonTypeDTO;

import lombok.Data;

@Data
public class PersonTypeResponse {

	private Long id;

	private String type;

	public PersonTypeResponse(PersonTypeDTO dto) {
		id = dto.getId();
		type = dto.getType();
	}

}
