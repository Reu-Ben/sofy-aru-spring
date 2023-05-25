package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateBusinessLineParentRequest;
import com.softmelon.sofy.request.UpdateBusinessLineParentRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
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

	@GetMapping("/find-By-parent-Id/{id}")
	public ResponseEntity<?> findActivitiesOfABusinessLine(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(businessLineTypeService.findBusinessLinesByParentId(id));
	}

	@PostMapping("/create-parent")
	public ResponseEntity<?> create(@RequestBody CreateBusinessLineParentRequest req) {
		businessLineTypeService.createParent(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/update-parent")
	public ResponseEntity<?> update(@RequestBody UpdateBusinessLineParentRequest req) {
		businessLineTypeService.updateParent(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}
