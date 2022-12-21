package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class TeamMemberDTO extends AuditDTO {

	private Long id;

	private ProjectDTO project;

	private UserDTO member;

	private String cost;
}
