package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
@CrossOrigin("*")
public class ProjectController {

	@Autowired
	private ProjectService projectService;
	
	@GetMapping("/findAll")
	public ResponseEntity<?> getAllProjects(){
		return ResponseEntity.status(HttpStatus.OK).body(projectService.getAllProjects());
	}
	
}
