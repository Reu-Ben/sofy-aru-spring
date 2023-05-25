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

import com.softmelon.sofy.request.CreateChildBusinessLine;
import com.softmelon.sofy.request.UpdateBusinessLineParentRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.BusinessLineService;

@RestController
@RequestMapping("/api/v1/businessLine")
@CrossOrigin("*")
public class BusinessLineController {

	@Autowired
	private BusinessLineService businessLineService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getAllBusinessLines() {
		return ResponseEntity.status(HttpStatus.OK).body(businessLineService.findBusinessLines());
	}

	@PostMapping("/create-child")
	public ResponseEntity<?> createChildBusinessLine(@RequestBody CreateChildBusinessLine req) {
		businessLineService.createChild(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/update-child")
	public ResponseEntity<?> updateChildBusinessLine(@RequestBody UpdateBusinessLineParentRequest req) {
		businessLineService.update(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}
