package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class PersonBelonginListDTO extends AuditDTO {

	private Long id;

	private String type;

	private String notes;
}
