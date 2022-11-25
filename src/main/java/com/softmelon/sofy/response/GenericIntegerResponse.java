package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class GenericIntegerResponse {

	private Integer value;

	public GenericIntegerResponse(Integer val) {
		this.value = val;
	}
}
