package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.UpdateCandidationStateRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.CandidatedProjectsService;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/candidatedProjects")
public class CandidatedProjectsController {

	@Autowired
	private CandidatedProjectsService cProjectsService;

	// Update CandidationState
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCandidationState(@PathVariable("id") Long id,
			@RequestBody UpdateCandidationStateRequest request) {
		cProjectsService.updateCandidationState(request, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	// Get id, date, state, and notes from CandidatedProject
	@GetMapping("/get-candidatedProjectId/{candidatedProjectId}")
    public ResponseEntity<?> getCandidatedProject(@PathVariable("candidatedProjectId") Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(cProjectsService.getCandidatedProjectResponses(id));
    }

}
