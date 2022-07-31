package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProjectDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private String description;

	private String type;

	private String state;

	private Date startDate;

	private Date endDate;

	private CompanyDTO company;

	private InteractionsDTO interaction;
}
