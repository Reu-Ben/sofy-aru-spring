package com.softmelon.sofy.errorhandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.softmelon.sofy.exceptions.CandidateExistsException;
import com.softmelon.sofy.exceptions.CountryNotFoundException;
import com.softmelon.sofy.exceptions.EmailFailureException;
import com.softmelon.sofy.exceptions.EmailInvalid;
import com.softmelon.sofy.exceptions.FileUploadFailedException;
import com.softmelon.sofy.exceptions.MethodNotAvailableException;
import com.softmelon.sofy.exceptions.PagableException;
import com.softmelon.sofy.exceptions.PasswordMisMatchException;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.exceptions.UserExistsException;
import com.softmelon.sofy.exceptions.UserNotFoundException;

@RestControllerAdvice
public class ControllerAdvice {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> resourceNotFoundExcepEntity(ResourceNotFoundException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<?> handleUserNotFoundException(UserNotFoundException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(CountryNotFoundException.class)
	public ResponseEntity<?> handleCountryNotFoundException(CountryNotFoundException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(UserExistsException.class)
	public ResponseEntity<?> handleUserExistsException(UserExistsException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<?> handleBadCredentialsException(BadCredentialsException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(PagableException.class)
	public ResponseEntity<?> handlePagableException(PagableException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(MethodNotAvailableException.class)
	public ResponseEntity<?> handleMethodNotAvailableException(MethodNotAvailableException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(FileUploadFailedException.class)
	public ResponseEntity<?> handleFileUploadFailedException(FileUploadFailedException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(EmailInvalid.class)
	public ResponseEntity<?> handleEmailInvalidException(EmailInvalid ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(PasswordMisMatchException.class)
	public ResponseEntity<?> handlePasswordMisMatchException(PasswordMisMatchException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(CandidateExistsException.class)
	public ResponseEntity<?> handleCandidateExistsException(CandidateExistsException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(EmailFailureException.class)
	public ResponseEntity<?> handleEmailFailureException(EmailFailureException ex) {
		Map<String, String> response = new HashMap<>();
		response.put("message", ex.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

}
