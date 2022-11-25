package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.BirthdaySettingsDTO;

import lombok.Data;

@Data
public class BirthdaySettingsResponse {

	private Long id;

	private Integer days;

	public BirthdaySettingsResponse(BirthdaySettingsDTO dto) {
		id = dto.getId();
		days = dto.getDays();
	}
}
