package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.RateService;

@RestController
@RequestMapping("/api/v1/rates")
@CrossOrigin("*")
public class TariffsController {

	@Autowired
	private RateService rateService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAllRates() {
		return ResponseEntity.status(HttpStatus.OK).body(rateService.getRates());
	}
}
