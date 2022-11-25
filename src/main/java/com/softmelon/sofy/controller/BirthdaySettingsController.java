package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.BirthdaySettingsRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.BirthdaySettingsService;

@RequestMapping("/api/v1/birthday")
@RestController
@CrossOrigin("*")
public class BirthdaySettingsController {

	@Autowired
	private BirthdaySettingsService birthdayService;

	@PutMapping("/update")
	public ResponseEntity<?> update(@RequestBody BirthdaySettingsRequest req) {
		birthdayService.updateSettings(req);
		return ResponseEntity.ok(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/read")
	public ResponseEntity<?> get() {
		return ResponseEntity.ok(birthdayService.getSettings());
	}
}
