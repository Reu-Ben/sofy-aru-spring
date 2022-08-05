package com.softmelon.sofy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.response.ListOfCoutrieResponse;
import com.softmelon.sofy.service.CountryService;

@RequestMapping("/api/v1/countries")
@RestController
@CrossOrigin("*")
public class CountryController {

	@Autowired
	private CountryService countryService;

	@GetMapping("/findAll")
	public ResponseEntity<List<ListOfCoutrieResponse>> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(countryService.findAllCountries());
	}

}
