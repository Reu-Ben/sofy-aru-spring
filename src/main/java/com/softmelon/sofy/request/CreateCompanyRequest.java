package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class CreateCompanyRequest {

	private String name;

	private String address;

	private String sector;

	private String phone;

	private String email;

	private String country;
}
