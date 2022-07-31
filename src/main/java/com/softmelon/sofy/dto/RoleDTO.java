package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AbstractDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class RoleDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String role;

}
