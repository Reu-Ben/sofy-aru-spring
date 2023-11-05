package com.softmelon.sofy.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.repository.PersonRepository;
import com.softmelon.sofy.repository.ProjectRepository;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.response.GenericIntegerResponse;

@Service
public class HomeService {

	@Autowired
	private ProjectRepository projectService;

	@Autowired
	private CompanyRepository companyService;

	@Autowired
	private PersonRepository personService;

	@Autowired
	private UserRepository userService;

	public List<GenericIntegerResponse> numebrOfProjects() {
		return Arrays.asList(new GenericIntegerResponse((int) projectService.count()));
	}

	public List<GenericIntegerResponse> numberOfCompanies() {
		return Arrays.asList(new GenericIntegerResponse((int) companyService.count()));
	}

	public List<GenericIntegerResponse> numberOfUsers() {
		return Arrays.asList(new GenericIntegerResponse((int) userService.count()));
	}

	public List<GenericIntegerResponse> numberOfPeople() {
		return Arrays.asList(new GenericIntegerResponse((int) personService.count()));
	}
}
