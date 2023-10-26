package com.softmelon.sofy.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.response.GenericIntegerResponse;

@Service
public class HomeService {

	@Autowired
	private ProjectService projectService;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private PersonService personService;

	@Autowired
	private UserService userService;

	@Cacheable("home-projects")
	public List<GenericIntegerResponse> numebrOfProjects() {
		return Arrays.asList(new GenericIntegerResponse(projectService.findAll().size()));
	}

	@Cacheable("home-companies")
	public List<GenericIntegerResponse> numberOfCompanies() {
		return Arrays.asList(new GenericIntegerResponse(companyService.findAll().size()));
	}

	@Cacheable("home-users")
	public List<GenericIntegerResponse> numberOfUsers() {
		return Arrays.asList(new GenericIntegerResponse(userService.findAll().size()));
	}

	@Cacheable("home-people")
	public List<GenericIntegerResponse> numberOfPeople() {
		return Arrays.asList(new GenericIntegerResponse(personService.findAll().size()));
	}
}
