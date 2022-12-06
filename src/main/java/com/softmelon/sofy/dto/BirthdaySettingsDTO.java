package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class BirthdaySettingsDTO extends AuditDTO {

	private Long id;

	private Integer days;
	
	private String mailTo;

}
