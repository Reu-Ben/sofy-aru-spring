package com.softmelon.sofy.request;

import java.util.List;

import lombok.Data;

@Data
public class CreateUserRequest {

	private List<Long> roleId;

	private String email;

	private String name;

	private String surname;

	private String initials;

	private String message;

	private String contact;

	private HourlyRateRequest hourlyRateRequest;

}
