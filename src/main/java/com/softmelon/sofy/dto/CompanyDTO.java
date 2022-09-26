package com.softmelon.sofy.dto;

import java.util.ArrayList;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CompanyDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private List<ProjectDTO> projects = new ArrayList<>();

}