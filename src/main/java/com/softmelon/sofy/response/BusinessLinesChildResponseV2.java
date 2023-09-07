package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.BusinessLineDTO;

import lombok.Data;

@Data
public class BusinessLinesChildResponseV2 {

	private Long id;

	private String line;

	private String parent;

	public BusinessLinesChildResponseV2(BusinessLineDTO dto, String parent) {
		id = dto.getId();
		line = dto.getBusinessLine();
		this.parent = parent;
	}
}