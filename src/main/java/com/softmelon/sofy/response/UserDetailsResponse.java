package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.security.UserDetailsImplementatation;

import lombok.Data;

@Data
public class UserDetailsResponse {

	private List<UserRolesResponse> roles;

	private String email;

	private Long uId;

	private String displayName;

	private Boolean isActive;

	private String avatar;

	public UserDetailsResponse(UserDetailsImplementatation user) {
		roles = user.getAuthorities().stream().map(role -> new UserRolesResponse(role.getAuthority()))
				.collect(Collectors.toList());
		email = user.getEmail();
		uId = user.getId();
		displayName = user.getFullName();
		isActive = user.isEnabled();
 	}
}