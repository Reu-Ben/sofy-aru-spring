package com.softmelon.sofy.dto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

	private Set<ProjectDTO> projects = new HashSet<>();

	private List<ProjectDTO> candidatedProjects;

}
