package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class BirthdaySettingsRequest {
	
	private Long id;
	
	private Integer days;
	
	private String mailTo;
	
}
