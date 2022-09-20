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

	private String name;

	private String surname;

	private Boolean status;

	private String avatar;

	private Integer numberOfProjects;

	public ListOfUsersResponse(UserDTO user, Integer numberOfProjects) {
		id = user.getId();
		email = user.getEmail();
		role = user.getAuthority().stream().map(RoleDTO::getRole).collect(Collectors.toList());
		name = user.getName();
		this.numberOfProjects = numberOfProjects;
		surname = user.getSurname();
		status = user.getIsActive();
		avatar = user.getAvatar();
	}

	public ListOfUsersResponse(UserDTO user) {
		id = user.getId();
		email = user.getEmail();
		role = user.getAuthority().stream().map(RoleDTO::getRole).collect(Collectors.toList());
		name = user.getName();
		surname = user.getSurname();
		status = user.getIsActive();
		avatar = user.getAvatar();
	}
}
