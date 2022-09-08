package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.BusinessLineDTO;

import lombok.Data;

@Data
public class BusinessResponse {

	private Long id;

	private String line;

	public BusinessResponse(BusinessLineDTO business) {
		this.id = business.getId();
		this.line = business.getBusinessLine();
	}
}
