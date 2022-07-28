package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

	private ProjectService projectService;
}
