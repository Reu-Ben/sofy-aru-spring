package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.RoleDTO;

import lombok.Data;

@Data
public class RolesResponse {

	private Long id;

	private String name;

	public RolesResponse(RoleDTO role) {
		id = role.getId();
		name = role.getRole();	
	}
}
