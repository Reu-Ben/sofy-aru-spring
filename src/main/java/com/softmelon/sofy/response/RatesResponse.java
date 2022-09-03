package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class RatesResponse {
	
	private String rate;

	public RatesResponse(String rate) {
		this.rate = rate;
	}
}
