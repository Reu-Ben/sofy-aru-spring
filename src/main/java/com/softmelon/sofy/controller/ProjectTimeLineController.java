package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateProjectTimeLineRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.ProjectTimelineService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/project-timeLines")
public class ProjectTimeLineController {

	@Autowired
	private ProjectTimelineService projectTimelineService;

	@PostMapping("/create")
	public ResponseEntity<?> createProjectTimeLine(@RequestBody CreateProjectTimeLineRequest request) {
		projectTimelineService.createTimeLine(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/get-cards")
	public ResponseEntity<?> getCards() {
		return ResponseEntity.status(HttpStatus.OK).body(projectTimelineService.getCards());
	}

}