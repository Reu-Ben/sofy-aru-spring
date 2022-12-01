package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class CandidatedProjectsDTO extends AuditDTO {

	private Long id;

	private Date date;

	private String notes;

	private ProjectDTO project;

	private CandidationStateDTO state;

	private PersonDTO candidate;

}
