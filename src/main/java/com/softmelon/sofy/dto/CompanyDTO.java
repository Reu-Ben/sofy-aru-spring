package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.List;

import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.model.Document;
import com.softmelon.sofy.model.Offer;
import com.softmelon.sofy.model.Person;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.model.Sector;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CompanyDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String uniqueCode;

	private String name;

	private String address;

	private String webUrl;

	private Boolean active;

	private Boolean noTouch;

	private String phone;

	private String notes;

	private String email;

	@OneToOne
	private Sector sector;

	private NumOfEmployeesEnum numberOfEmployees;

	@OneToOne
	private User aruReferee;

	@OneToMany(mappedBy = "company")
	private List<ProjectDTO> projects;

	@OneToMany(mappedBy = "company")
	private List<DocumentDTO> documents;

	@OneToMany(mappedBy = "company")
	private List<PersonDTO> companyReferee;

	@OneToMany
	private List<OfferDTO> offers;

	// TO REVIEW
	private String socialCircle;

	// TO REVIEW
	private String marketingCampaign;
}
