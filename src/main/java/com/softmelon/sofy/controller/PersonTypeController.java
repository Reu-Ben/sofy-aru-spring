package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.PersonTypeService;

@RestController
@RequestMapping("/api/v1/person-type")
@CrossOrigin("*")
public class PersonTypeController {

	@Autowired
	private PersonTypeService personTypeService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findStatistic() {
		return ResponseEntity.status(HttpStatus.OK).body(personTypeService.getTypes());
	}

}
