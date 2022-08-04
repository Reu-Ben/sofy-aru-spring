package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.model.UserInformation;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class LanguageDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private UserInformation userInformation;
}
