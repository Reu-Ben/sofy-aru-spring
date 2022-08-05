package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.LanguageDTO;

import lombok.Data;

@Data
public class LanguagesResponse {

	private Long id;
	
	private String name;
	
	public LanguagesResponse(LanguageDTO language) {
		id = language.getId();
		name = language.getName();
	}
}
