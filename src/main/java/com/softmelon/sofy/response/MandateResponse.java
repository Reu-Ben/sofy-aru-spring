package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.MandateDTO;

import lombok.Data;

@Data
public class MandateResponse {

	private Long id;

	private String type;

	public MandateResponse(MandateDTO mandate) {
		this.id = mandate.getId();
		this.type = mandate.getType();
	}
}
