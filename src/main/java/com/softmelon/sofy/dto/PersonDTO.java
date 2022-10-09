package com.softmelon.sofy.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.BelonginListEnum;
import com.softmelon.sofy.staticEnum.SexEnum;
import com.softmelon.sofy.staticEnum.StateEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class PersonDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private String surname;

	private SexEnum sex;

	private Date dateOfBirth;

	private StateEnum state;

	private String residenceAddress;

	private String npa;

	private String municipality;

	private CountryDTO nation;

	private String nationality;

	private String eductionalTitle;

	private BelonginListEnum belongingList;

	private Boolean noTouch;

	private Boolean tribute;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

	private String mail;

	private String privateMail;

	private SectorDTO professionalSector;

	private String notes;

	private EductaionDTO education;

	private List<ProjectDTO> projects = new ArrayList<>();

	@ManyToMany
	private List<ProjectDTO> candidatedProjects;

}
