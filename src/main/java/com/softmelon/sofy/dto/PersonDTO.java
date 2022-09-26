package com.softmelon.sofy.dto;

import java.util.ArrayList;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.PersonTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class PersonDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private String surname;

	private String role;

	private CompanyDTO company;

	private PersonTypeEnum type;

	private List<ProjectDTO> projects = new ArrayList<>();

	private List<ProjectDTO> candidatedProjects;

}
