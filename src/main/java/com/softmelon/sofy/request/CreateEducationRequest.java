package com.softmelon.sofy.request;

import java.util.List;

import lombok.Data;

@Data
public class CreateEducationRequest {

	private String education;

	private List<Long> languageIds;

	private String techSkills;

	private String salary;

}
