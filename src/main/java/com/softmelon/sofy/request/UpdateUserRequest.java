package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class UpdateUserRequest {

	private String password;

	private String email;

	private String name;

	private String surname;

	private String initials;

	private String contact;

	private HourlyRateRequest hourlyRateRequest;

}
