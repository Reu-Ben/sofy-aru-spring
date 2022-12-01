package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class CandidationStateDTO extends AuditDTO {

	private Long id;

	private String state;
}
