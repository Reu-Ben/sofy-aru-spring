package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.RoleDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Role;
import com.softmelon.sofy.response.RolesResponse;

@Service
public class RoleService extends PublicService<Role, RoleDTO> {

	public List<RolesResponse> findAllRoles() {
		return super.findAll().stream().map(role -> new RolesResponse(role)).collect(Collectors.toList());
	}
}
