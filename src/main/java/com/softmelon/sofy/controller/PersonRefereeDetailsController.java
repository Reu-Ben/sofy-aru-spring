package com.softmelon.sofy.controller;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.PersonRefereeDetailsService;

@RestController
@RequestMapping("/api/v1/person-referee-details")
@CrossOrigin("*")
public class PersonRefereeDetailsController {
	
	@Autowired
	private PersonRefereeDetailsService personRefereeDetailsService;
	
	@GetMapping("/findAll/{id}")
	public ResponseEntity<?> findAllByPersonRefereeDetails(@PathVariable("id") Long id){
		return ResponseEntity.status(HttpStatus.OK).body(personRefereeDetailsService.);
	}

}
