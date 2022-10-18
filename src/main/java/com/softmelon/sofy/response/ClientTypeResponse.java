package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ClientTypesDTO;

import lombok.Data;

@Data
public class ClientTypeResponse {

	private Long id;

	private String type;

	public ClientTypeResponse(ClientTypesDTO dto) {
		id = dto.getId();
		type = dto.getType();
	}
}
