package com.softmelon.sofy.dto;

import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class EductaionDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String education;

	private List<LanguageDTO> languages;

	private String techSkills;

	private String salary;

}
