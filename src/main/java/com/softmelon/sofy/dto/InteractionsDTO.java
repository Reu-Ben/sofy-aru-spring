package com.softmelon.sofy.dto;

import java.sql.Time;
import java.util.Date;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.InteractionTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class InteractionsDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private InteractionTypeEnum type;

	private List<ProjectDTO> projectName;

	private List<CandidateDTO> candidate;

	private List<UserDTO> collaborator;

	private String activity;

	private Date date;

	private Time hours;

	private CompanyDTO company;

}
