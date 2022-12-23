package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateProjectTimeLineRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.ProjectTimelineService;
import com.softmelon.sofy.service.TeamMemberService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/project-timeLines")
public class ProjectTimeLineController {

	@Autowired
	private ProjectTimelineService projectTimelineService;

	@Autowired
	private TeamMemberService memberService;

	@GetMapping("/t/{mId}/{cId}")
	public ResponseEntity<?> getCo(@PathVariable("mId") Long mId, @PathVariable("cId") Long cId) {
		return ResponseEntity.status(HttpStatus.OK).body(memberService.findByMemberIdAndProjectId(mId, cId));
	}

	@PostMapping("/create")
	public ResponseEntity<?> createProjectTimeLine(@RequestBody CreateProjectTimeLineRequest request) {
		projectTimelineService.createTimeLine(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/get-cards")
	public ResponseEntity<?> getCards() {
		return ResponseEntity.status(HttpStatus.OK).body(projectTimelineService.getCards());
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody CreateProjectTimeLineRequest request) {
		projectTimelineService.updateTimeLine(id, request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(projectTimelineService.getById(id));
	}

	@GetMapping("/findAllNonInvoicedByProjectId/{id}")
	public ResponseEntity<?> findAllNonInvoicedByProjectId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(projectTimelineService.findAllNonInvoicedByProjectId(id));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable("id") Long id) {
		projectTimelineService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}