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

	private ProjectActivityTypeDTO activityType;

	private Date date;

	private String hours;

	private String mins;

	private String activityDetails;

	private CandidateDTO candidate;

}
