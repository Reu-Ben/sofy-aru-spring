package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.LanguageDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Language;
import com.softmelon.sofy.response.ListOfLanguagesResponse;

@Service
public class LanguageService extends PublicService<Language, LanguageDTO> {

	public List<ListOfLanguagesResponse> getLanguages() {
		return super.findAll().stream().map(l -> new ListOfLanguagesResponse(l)).collect(Collectors.toList());
	}
}
