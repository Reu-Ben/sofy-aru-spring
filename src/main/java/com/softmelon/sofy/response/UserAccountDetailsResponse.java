package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class UserAccountDetailsResponse {

	private Long id;

	private String name;

	private String avatar;

	private String surname;

	private String email;

	private Boolean status;

	private List<String> roles;

	public UserAccountDetailsResponse(UserDTO user) {
		id = user.getId();
		name = user.getName();
		avatar = user.getAvatar();
		surname = user.getSurname();
		email = user.getEmail();
		status = user.getIsActive();
		roles = user.getAuthority().stream().map(role -> role.getRole()).collect(Collectors.toList());
	}
}
