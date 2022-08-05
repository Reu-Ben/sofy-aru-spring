package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateUserRequest {

	private String name;

	private String surname;

	private String email;

	private String avatar;

	private String contact;

	private Long countryId;

	private Long roleId;
}
