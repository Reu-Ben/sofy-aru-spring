package com.softmelon.sofy.security.api;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.LoginRequest;
import com.softmelon.sofy.response.LoggedUser;
import com.softmelon.sofy.response.LoginResponse;
import com.softmelon.sofy.security.service.UserSecurityService;
import com.softmelon.sofy.service.InvoiceGenerationService;

@RestController
@CrossOrigin("*")
public class AuthenticationController {

	@Autowired
	private UserSecurityService userSecurityService;

	@Autowired
	private InvoiceGenerationService invoiceService;

	public ResponseEntity<LoggedUser> loggedUser() {
		return ResponseEntity.status(HttpStatus.OK).body(new LoggedUser());
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
		return ResponseEntity.status(HttpStatus.OK).body(userSecurityService.login(loginRequest));
	}

	@GetMapping("/test")
	public ResponseEntity<?> invoiceServiceGet() throws IOException {
		invoiceService.overRideOldTemplateFile();
		return ResponseEntity.status(HttpStatus.OK).body("SAVED");
	}

}
