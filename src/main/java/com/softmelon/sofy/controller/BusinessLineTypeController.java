package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.BusinessLineTypeService;

@RestController
@RequestMapping("/api/v1/businessType")
@CrossOrigin("*")
public class BusinessLineTypeController {

	@Autowired
	private BusinessLineTypeService businessLineTypeService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getAllBusinessLines() {
		return ResponseEntity.status(HttpStatus.OK).body(businessLineTypeService.findBusinessLines());
	}
	
	
}
