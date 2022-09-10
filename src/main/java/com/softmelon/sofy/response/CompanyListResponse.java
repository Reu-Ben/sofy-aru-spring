package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CompanyDTO;

import lombok.Data;

@Data
public class CompanyListResponse {

	private Long id;

	private String name;

	public CompanyListResponse(CompanyDTO company) {
		id = company.getId();
		name = company.getName();
	}
	

}