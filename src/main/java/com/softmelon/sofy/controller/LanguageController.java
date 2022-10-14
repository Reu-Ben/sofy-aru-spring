package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.LanguageService;

@RestController
@RequestMapping("/api/v1/languages")
@CrossOrigin("*")
public class LanguageController {

	@Autowired
	private LanguageService languageService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getLanguages() {
		return ResponseEntity.status(HttpStatus.OK).body(languageService.getLanguages());
	}

}
