package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProjectTimeLineDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private Date date;

	private Float hours;

	private Float mins;

	private String details;

	private BusinessLineDTO activityType;

	private UserDTO collaborator;

	private ProjectDTO project;

	private PersonDTO candidate;

	private Boolean invoiced;

	private Float origionalMins;

}
