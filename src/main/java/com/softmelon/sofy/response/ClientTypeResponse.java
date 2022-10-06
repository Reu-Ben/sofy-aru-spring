package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class ClientTypeResponse {

	private Long id;

	private String type;

	public ClientTypeResponse(Long id, String type) {
		this.id = id;
		this.type = type;
	}
}
