package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class ListOfUsersResponse {

	private String email;

	private String role;

	private String name;

	private String surname;

	private Boolean status;

	public ListOfUsersResponse(UserDTO user) {
		/* email = user.getEmail();
		//role = user.getAuthority(). .getRole();
		name = user.getName();
		surname = user.getSurname();
		//status = user.isActive(); */
	}
}
