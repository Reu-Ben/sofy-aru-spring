package com.softmelon.sofy.model;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.dto.CandidatedProjectsDTO;

import lombok.Data;

@Data
public class CandidationStateHistoryDTO extends AuditDTO{
	
	private Long id;

	private CandidatedProjectsDTO candidation;

	private String state;

	private String date;
}
