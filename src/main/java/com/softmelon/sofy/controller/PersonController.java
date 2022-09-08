package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.PersonService;

@RestController
@RequestMapping("/api/v1/persons")
@CrossOrigin("*")
public class PersonController {
	
	@Autowired
	private PersonService personService;
	
	
	@GetMapping("/findAll")
	public ResponseEntity<?> readPersonByIdAndName() {
		return ResponseEntity.ok(personService.getAllPersonName());
	}

}
