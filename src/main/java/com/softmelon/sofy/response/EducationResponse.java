package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.EductaionDTO;

import lombok.Data;

@Data
public class EducationResponse {

	private String education;

	private List<LanguagesResponseV1> languageIds;

	private String techSkills;

	private String salary;

	public EducationResponse(EductaionDTO education) {
		this.education = education.getEducation();
		languageIds = education.getLanguages().stream().map(l -> new LanguagesResponseV1(l))
				.collect(Collectors.toList());
		techSkills = education.getTechSkills();
		salary = education.getSalary();
	}

}
