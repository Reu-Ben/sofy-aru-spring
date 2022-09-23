package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.ThirdPartyService;

@RestController
@RequestMapping("/api/v1/thirdParties")
@CrossOrigin("*")
public class ThirdPartyController {

	@Autowired
	private ThirdPartyService thirdPartyService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(thirdPartyService.findAll());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable("id") Long id) {
		thirdPartyService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}
