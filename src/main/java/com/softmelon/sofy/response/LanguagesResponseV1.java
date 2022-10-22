package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.LanguageDTO;

import lombok.Data;

@Data
public class LanguagesResponseV1 {

	private Long id;

	private String language;

	public LanguagesResponseV1(LanguageDTO language) {
		id = language.getId();
		this.language = language.getName();
	}
}
