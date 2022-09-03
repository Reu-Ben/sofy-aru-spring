package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class RatesResponse {
	
	private String type;

	public RatesResponse(String rate) {
		this.type = rate;
	}
}
