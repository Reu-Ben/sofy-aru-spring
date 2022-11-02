package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonBelonginListDTO;

import lombok.Data;

@Data
public class BelongingListResponseV1 {

	private Long id;

	private String type;

	private String description;

	public BelongingListResponseV1(PersonBelonginListDTO dto) {
		System.out.println("DETAILS : " + dto.toString());
		id = dto.getId();
		type = dto.getType();
		if (dto.getNotes() != null) {
			description = dto.getNotes();
		} else {
			description = "N/A";
		}
	}

}
