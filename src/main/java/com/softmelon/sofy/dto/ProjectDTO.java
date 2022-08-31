package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.List;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ProjectDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	private CompanyDTO company;

	@OneToOne(mappedBy = "project")
	private MandateDTO mandate;

	private String description;

	private Date startDate;

	private Date endDate;

	private String hoursBudget;

	@OneToOne
	private UserDTO projectManager;

	@OneToMany(mappedBy = "project")
	private List<CandidateDTO> candidates;

	private String notes;

	private String rate;

	@OneToMany
	private List<ProjectDTO> refreeProjects;

	private String invoiceReferee;

	@OneToMany
	private List<ProjectTimeLineDTO> timeLine;

	private String thirdPartyCosts; // TO REVIEW
}
