package com.softmelon.sofy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {

	@Autowired
	private ProjectService projectService;

	public Integer numebrOfProjects() {
		return projectService.findAll().size();
	}
}
