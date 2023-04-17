package com.softmelon.sofy.security.api;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.LoginRequest;
import com.softmelon.sofy.request.OtpRefreshRequest;
import com.softmelon.sofy.request.OtpValidationRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.LoggedUser;
import com.softmelon.sofy.security.service.UserSecurityService;

@RestController
@CrossOrigin("*")
public class AuthenticationController {

	@Autowired
	private UserSecurityService userSecurityService;

	public ResponseEntity<LoggedUser> loggedUser() {
		return ResponseEntity.status(HttpStatus.OK).body(new LoggedUser());
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) throws IOException {
		return ResponseEntity.status(HttpStatus.OK)
				.body(CustomResponseBuilder.build("userId", userSecurityService.login(loginRequest)));
	}

	@PostMapping("/validate-otp")
	public ResponseEntity<?> validateOtp(@RequestBody OtpValidationRequest req) {
		return ResponseEntity.status(HttpStatus.OK)
				.body(userSecurityService.validateOtp(req.getOtp(), req.getUserId()));
	}

	@PostMapping("/refresh-otp")
	public ResponseEntity<?> refreshOTP(@RequestBody OtpRefreshRequest req) throws IOException {
		userSecurityService.refreshOtp(req.getUserId());
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}