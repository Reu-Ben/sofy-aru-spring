package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class UserDetailsResponseV2 {

	private Long id;

	private List<UserRolesResponse> roles;

	private String email;

	private String name;

	private String surname;

	private Boolean isActive;

	private String avatar;

	private List<ListOfProjectsResponse> projects;

	private String roleString;

	private Integer activeProjects;

	private String initials;

	public UserDetailsResponseV2(UserDTO user, List<ListOfProjectsResponse> projects, Integer activeProjects) {
		this.roleString = " ";
		id = user.getId();
		initials = user.getInitials();
		email = user.getEmail();
		name = user.getName();
		surname = user.getSurname();
		isActive = user.getIsActive();
		this.projects = projects;
		roles = user.getAuthority().stream().map(r -> new UserRolesResponse(r.getRole())).collect(Collectors.toList());

		user.getAuthority().forEach(r -> {
			this.roleString += r.getRole() + " ,";
		});
		avatar = user.getAvatar();
		this.activeProjects = activeProjects;
	}

}