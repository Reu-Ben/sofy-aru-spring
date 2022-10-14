package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.LanguageDTO;

import lombok.Data;

@Data
public class ListOfLanguagesResponse {

	private Long id;

	private String language;

	public ListOfLanguagesResponse(LanguageDTO language) {
		id = language.getId();
		this.language = language.getName();
	}
}
