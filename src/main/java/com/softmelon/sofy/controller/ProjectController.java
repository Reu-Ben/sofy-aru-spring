package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

	@Autowired
	private ProjectService projectService;
	
	@GetMapping("/")
	public String test() {
		return projectService.read(1L).getDescription();
	}

}

