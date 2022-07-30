package com.softmelon.sofy.errorhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.softmelon.sofy.exceptions.ResourceNotFoundException;

@RestControllerAdvice
public class ControllerAdvice {
	
	private Map<String, String> response = new HashMap<>();
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> resourceNotFoundExcepEntity(ResourceNotFoundException ex) {
		response.put("mesasge :", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
}
