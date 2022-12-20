package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.RoleDTO;
import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class ListOfUsersResponse {

	private Long id;

	private String email;

	private List<String> role;

	private String avater;

	private String name;

	private String surname;

	private Boolean status;

	private Integer numberOfProjects;

	private Integer closedProjects;

	public ListOfUsersResponse(UserDTO user, Integer numberOfProjects, Integer closedProjects) {
		id = user.getId();
		email = user.getEmail();
		role = user.getAuthority().stream().map(RoleDTO::getRole).collect(Collectors.toList());
		name = user.getName();
		this.numberOfProjects = numberOfProjects;
		surname = user.getSurname();
		status = user.getIsActive();
		this.avater = user.getAvatar();
		this.closedProjects = closedProjects;
	}

	public ListOfUsersResponse(UserDTO user) {
		id = user.getId();
		email = user.getEmail();
		role = user.getAuthority().stream().map(RoleDTO::getRole).collect(Collectors.toList());
		name = user.getName();
		surname = user.getSurname();
		this.avater = user.getAvatar();
		status = user.getIsActive();
	}
}
