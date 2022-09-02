package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.MandateService;

@RestController
@RequestMapping("/api/v1/mandates")
@CrossOrigin("*")
public class MandateController {

	@Autowired
	private MandateService mandateService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(mandateService.findAllMandates());
	}
}
