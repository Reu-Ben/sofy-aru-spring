package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.HomeService;

@RestController
@RequestMapping("/api/v1/home")
@CrossOrigin("*")
public class HomeController {

	@Autowired
	private HomeService homeService;

	@GetMapping("/projects")
	public ResponseEntity<?> numerOfProjects() {
		return ResponseEntity.status(HttpStatus.OK).body(homeService.numebrOfProjects());
	}
	
	@GetMapping("/companies")
	public ResponseEntity<?> companies() {
		return ResponseEntity.status(HttpStatus.OK).body(homeService.numberOfCompanies());
	}
	
	@GetMapping("/people")
	public ResponseEntity<?> people() {
		return ResponseEntity.status(HttpStatus.OK).body(homeService.numberOfPeople());
	}
	
	@GetMapping("/users")
	public ResponseEntity<?> users() {
		return ResponseEntity.status(HttpStatus.OK).body(homeService.numberOfPeople());
	}

}
